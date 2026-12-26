package com.nahwumastery.app.ui.screens.materi

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nahwumastery.app.data.model.Lesson
import com.nahwumastery.app.ui.components.*
import com.nahwumastery.app.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MateriScreen(
    viewModel: MainViewModel,
    levelId: String? = null,
    onLessonClick: (String) -> Unit,
    onBackClick: () -> Unit,
    startInSearch: Boolean = false
) {
    val allProgress by viewModel.allProgress.collectAsState()
    val lockedLessonIds by viewModel.lockedLessonIds.collectAsState()
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showSearch by rememberSaveable { mutableStateOf(startInSearch) }

    val level = levelId?.let { viewModel.getLevelById(it) }
    val lessons = level?.lessons ?: viewModel.levels.flatMap { it.lessons }
    val displayLessons = remember(showSearch, searchQuery, levelId) {
        if (showSearch && searchQuery.trim().length >= 2) viewModel.searchLessons(searchQuery) else lessons
    }
    val searchFocus = remember { FocusRequester() }
    LaunchedEffect(showSearch) {
        if (showSearch && searchQuery.isEmpty()) searchFocus.requestFocus()
    }
    val closeSearch = {
        searchQuery = ""
        if (startInSearch) onBackClick() else showSearch = false
    }
    BackHandler(enabled = showSearch && !startInSearch) { closeSearch() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (showSearch) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Cari materi...") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().focusRequester(searchFocus),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                            )
                        )
                    } else {
                        Column {
                            Text(
                                text = level?.title ?: "Semua Materi",
                                fontWeight = FontWeight.Bold
                            )
                            if (level != null) {
                                Text(
                                    text = level.titleAr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (showSearch) closeSearch() else onBackClick()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = { if (showSearch) closeSearch() else showSearch = true }) {
                        Icon(
                            if (showSearch) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = if (showSearch) "Tutup pencarian" else "Cari"
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (displayLessons.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    Text(text = "📚", style = MaterialTheme.typography.displayLarge)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (showSearch) "Tidak ditemukan materi untuk \"$searchQuery\""
                        else "Belum ada materi",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (level != null && !showSearch) {
                    item {
                        Text(
                            text = level.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }

                items(displayLessons, key = { it.id }) { lesson ->
                    val isCompleted = allProgress.any { it.lessonId == lesson.id && it.completed }
                    val bestScoreState by remember(lesson.id) { viewModel.getBestScore(lesson.id) }
                        .collectAsState(initial = null)

                    LessonCard(
                        lesson = lesson,
                        isCompleted = isCompleted,
                        bestScore = bestScoreState,
                        isLocked = lesson.id in lockedLessonIds,
                        onClick = { onLessonClick(lesson.id) }
                    )
                }
            }
        }
    }
}
