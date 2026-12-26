package com.nahwumastery.app.ui.screens.quiz

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nahwumastery.app.data.model.QuizQuestion
import com.nahwumastery.app.data.model.QuizType
import com.nahwumastery.app.ui.components.QuizOptionButton
import com.nahwumastery.app.ui.theme.*
import com.nahwumastery.app.viewmodel.MainViewModel
import java.util.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: MainViewModel,
    lessonId: String,
    onBackClick: () -> Unit,
    onFinish: () -> Unit
) {
    val lesson = viewModel.getLessonById(lessonId)
    val questions = lesson?.quizQuestions ?: emptyList()

    val activeQuizLessonId by viewModel.activeQuizLessonId.collectAsState()
    val currentIndex by viewModel.currentQuizIndex.collectAsState()
    val quizScore by viewModel.quizScore.collectAsState()
    val quizFinished by viewModel.quizFinished.collectAsState()
    val selectedAnswer by viewModel.selectedAnswer.collectAsState()
    val showResult by viewModel.showResult.collectAsState()

    val quizSeed by viewModel.quizSeed.collectAsState()

    // Start once per visit. The flag survives rotation; after process death the
    // ViewModel is empty again, so the quiz restarts.
    var started by rememberSaveable(lessonId) { mutableStateOf(false) }
    LaunchedEffect(lessonId) {
        if (!started || viewModel.activeQuizLessonId.value != lessonId) {
            viewModel.startQuiz(lessonId)
            started = true
        }
    }

    if (!started || activeQuizLessonId != lessonId) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    if (quizFinished) {
        QuizResultScreen(
            score = quizScore,
            total = questions.size,
            lessonTitle = lesson?.title ?: "",
            onRetry = { viewModel.startQuiz(lessonId) },
            onFinish = onFinish
        )
        return
    }

    if (questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📝", fontSize = 48.sp)
                Spacer(Modifier.height(8.dp))
                Text("Tidak ada quiz untuk materi ini")
                Spacer(Modifier.height(16.dp))
                Button(onClick = onBackClick) { Text("Kembali") }
            }
        }
        return
    }

    val currentQuestion = questions[currentIndex]
    var selectedWordIndices by rememberSaveable(currentQuestion.id) { mutableStateOf<List<Int>>(emptyList()) }
    val shuffledWordIndices = remember(currentQuestion.id) {
        val indices = currentQuestion.options.indices.toMutableList()
        if (indices.size > 1) {
            indices.shuffle(Random(currentQuestion.id.hashCode().toLong()))
            if (indices == currentQuestion.options.indices.toList()) {
                indices.add(indices.removeAt(0))
            }
        }
        indices.toList()
    }
    val optionOrder = remember(currentQuestion.id, quizSeed) {
        currentQuestion.options.indices.shuffled(Random(quizSeed + currentQuestion.id.hashCode()))
    }
    val arrangedWords = selectedWordIndices.map { currentQuestion.options[it] }
    val isArrangeCorrect = currentQuestion.type == QuizType.ARRANGE_SENTENCE &&
        (arrangedWords == currentQuestion.options ||
            currentQuestion.acceptedOrders.any { order ->
                arrangedWords == order.map { currentQuestion.options[it] }
            })
    val isAnswerCorrect = if (currentQuestion.type == QuizType.ARRANGE_SENTENCE) {
        isArrangeCorrect
    } else {
        selectedAnswer == currentQuestion.correctAnswer
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Quiz: ${lesson?.title ?: ""}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Soal ${currentIndex + 1} dari ${questions.size}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Progress bar
            item {
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
            }

            // Score display
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "$quizScore/${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Question
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        val typeLabel = when (currentQuestion.type) {
                            QuizType.MULTIPLE_CHOICE -> "Pilihan Ganda"
                            QuizType.GUESS_IRAB -> "Tebak I'rab"
                            QuizType.TRUE_FALSE -> "Benar / Salah"
                            QuizType.ARRANGE_SENTENCE -> "Susun Kalimat"
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                        ) {
                            Text(
                                text = typeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        if (currentQuestion.questionAr.isNotEmpty()) {
                            Text(
                                text = currentQuestion.questionAr,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                                lineHeight = 36.sp
                            )
                            Spacer(Modifier.height(12.dp))
                        }
                        Text(
                            text = currentQuestion.question,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Options by QuizType
            when (currentQuestion.type) {
                QuizType.TRUE_FALSE -> {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            currentQuestion.options.take(2).forEachIndexed { index, option ->
                                TrueFalseOptionCard(
                                    text = option,
                                    isTrueOption = index == 0,
                                    isSelected = selectedAnswer == index,
                                    isCorrectAnswer = index == currentQuestion.correctAnswer,
                                    showResult = showResult,
                                    onClick = { viewModel.selectAnswer(index) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
                QuizType.ARRANGE_SENTENCE -> {
                    item {
                        ArrangeSentenceSection(
                            words = currentQuestion.options,
                            shuffledIndices = shuffledWordIndices,
                            selectedIndices = selectedWordIndices,
                            showResult = showResult,
                            isCorrect = isArrangeCorrect,
                            onAddWord = { idx ->
                                if (!showResult && idx !in selectedWordIndices) {
                                    selectedWordIndices = selectedWordIndices + idx
                                }
                            },
                            onRemoveWord = { idx ->
                                if (!showResult) {
                                    selectedWordIndices = selectedWordIndices - idx
                                }
                            },
                            onReset = {
                                if (!showResult) {
                                    selectedWordIndices = emptyList()
                                }
                            }
                        )
                    }
                }
                QuizType.MULTIPLE_CHOICE, QuizType.GUESS_IRAB -> {
                    optionOrder.forEachIndexed { position, index ->
                        item {
                            QuizOptionButton(
                                text = currentQuestion.options[index],
                                index = position,
                                isSelected = selectedAnswer == index,
                                isCorrect = if (showResult) index == currentQuestion.correctAnswer else null,
                                showResult = showResult,
                                correctAnswer = optionOrder.indexOf(currentQuestion.correctAnswer),
                                onClick = { viewModel.selectAnswer(index) }
                            )
                        }
                    }
                }
            }

            // Explanation (shown after answer)
            if (showResult) {
                item {
                    AnimatedVisibility(visible = true, enter = fadeIn() + expandVertically()) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isAnswerCorrect)
                                    Color(0xFF2E7D32).copy(alpha = 0.08f)
                                else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = if (isAnswerCorrect) "✅ Benar!" else "❌ Salah!",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isAnswerCorrect)
                                        Color(0xFF2E7D32) else MaterialTheme.colorScheme.error
                                )
                                if (currentQuestion.type == QuizType.ARRANGE_SENTENCE && !isAnswerCorrect) {
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = "Susunan yang benar: ${currentQuestion.options.joinToString(" ")}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = currentQuestion.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // Action button
            item {
                Spacer(Modifier.height(8.dp))
                if (!showResult) {
                    val canSubmit = if (currentQuestion.type == QuizType.ARRANGE_SENTENCE) {
                        selectedWordIndices.size == currentQuestion.options.size
                    } else {
                        selectedAnswer >= 0
                    }
                    Button(
                        onClick = {
                            if (currentQuestion.type == QuizType.ARRANGE_SENTENCE) {
                                viewModel.submitArrangeAnswer(isArrangeCorrect)
                            } else {
                                viewModel.submitAnswer(currentQuestion.correctAnswer)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = canSubmit,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Text(
                            text = "Jawab",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    Button(
                        onClick = { viewModel.nextQuestion(questions.size) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Text(
                            text = if (currentIndex < questions.size - 1) "Soal Berikutnya" else "Lihat Hasil",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null)
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun QuizResultScreen(
    score: Int,
    total: Int,
    lessonTitle: String,
    onRetry: () -> Unit,
    onFinish: () -> Unit
) {
    val percentage = if (total > 0) (score * 100) / total else 0
    val passed = percentage >= 70

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .background(
                brush = Brush.verticalGradient(
                    colors = if (passed) listOf(IslamicGreenDark, IslamicGreen, IslamicGreenLight)
                    else listOf(Color(0xFF5D000F), Color(0xFF8B0020), Color(0xFFB71C1C))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (passed) "🎉" else "💪",
                    fontSize = 64.sp
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = if (passed) "Selamat!" else "Tetap Semangat!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (passed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = lessonTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))
                // Score circle
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            if (passed) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            else MaterialTheme.colorScheme.error.copy(alpha = 0.12f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$percentage%",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (passed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = "$score/$total benar",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(Modifier.height(24.dp))
                Text(
                    text = if (passed) "Anda lulus! Materi ini telah ditandai selesai."
                    else "Skor minimal 70% untuk lulus. Coba lagi ya!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = onFinish,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (passed) IslamicGreen else MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        text = if (passed) "Lanjut Belajar" else "Kembali",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
                if (!passed) {
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = onRetry,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Coba Lagi", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun TrueFalseOptionCard(
    text: String,
    isTrueOption: Boolean,
    isSelected: Boolean,
    isCorrectAnswer: Boolean,
    showResult: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        showResult && isCorrectAnswer -> Color(0xFF2E7D32)
        showResult && isSelected && !isCorrectAnswer -> MaterialTheme.colorScheme.error
        isSelected -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }
    val bgColor = when {
        showResult && isCorrectAnswer -> Color(0xFF2E7D32).copy(alpha = 0.12f)
        showResult && isSelected && !isCorrectAnswer -> MaterialTheme.colorScheme.error.copy(alpha = 0.12f)
        isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
        else -> MaterialTheme.colorScheme.surface
    }
    Surface(
        modifier = modifier
            .clickable(enabled = !showResult) { onClick() }
            .border(2.dp, borderColor, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        color = bgColor
    ) {
        Column(
            modifier = Modifier.padding(vertical = 24.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = if (isTrueOption) Icons.Default.CheckCircle else Icons.Default.Cancel,
                contentDescription = null,
                tint = if (showResult || isSelected) borderColor else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ArrangeSentenceSection(
    words: List<String>,
    shuffledIndices: List<Int>,
    selectedIndices: List<Int>,
    showResult: Boolean,
    isCorrect: Boolean,
    onAddWord: (Int) -> Unit,
    onRemoveWord: (Int) -> Unit,
    onReset: () -> Unit
) {
    val boxBorderColor = when {
        showResult && isCorrect -> Color(0xFF2E7D32)
        showResult && !isCorrect -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Susunan Kalimat Anda:",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (selectedIndices.isNotEmpty() && !showResult) {
                TextButton(onClick = onReset, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)) {
                    Text("Reset", style = MaterialTheme.typography.labelMedium)
                }
            }
        }

        // Answer tray (RTL)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 76.dp)
                .border(2.dp, boxBorderColor, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        ) {
            if (selectedIndices.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Ketuk kata-kata di bawah untuk menyusun kalimat (kanan ke kiri)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedIndices.forEach { idx ->
                            Surface(
                                modifier = Modifier.clickable(enabled = !showResult) { onRemoveWord(idx) },
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shadowElevation = 1.dp
                            ) {
                                Text(
                                    text = words[idx],
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Word bank (RTL)
        val remainingIndices = shuffledIndices.filter { it !in selectedIndices }
        if (remainingIndices.isNotEmpty()) {
            Text(
                text = "Pilihan Kata:",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    remainingIndices.forEach { idx ->
                        Surface(
                            modifier = Modifier
                                .clickable(enabled = !showResult) { onAddWord(idx) }
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                    RoundedCornerShape(12.dp)
                                ),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = words[idx],
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
