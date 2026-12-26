package com.nahwumastery.app.ui.screens.progress

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nahwumastery.app.ui.components.*
import com.nahwumastery.app.ui.theme.*
import com.nahwumastery.app.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(viewModel: MainViewModel) {
    val completedCount by viewModel.completedCount.collectAsState()
    val totalStudyDays by viewModel.totalStudyDays.collectAsState()
    val currentStreak by viewModel.currentStreak.collectAsState()
    val averageScore by viewModel.averageScore.collectAsState()
    val totalQuizzesTaken by viewModel.totalQuizzesTaken.collectAsState()
    val allProgress by viewModel.allProgress.collectAsState()
    val allQuizResults by viewModel.allQuizResults.collectAsState()
    val allBookmarks by viewModel.allBookmarks.collectAsState()
    val totalLessons = viewModel.getTotalLessons()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Progress Belajar", fontWeight = FontWeight.Bold)
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Overall progress
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Progress Keseluruhan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(16.dp))
                        val percentage = if (totalLessons > 0) (completedCount * 100) / totalLessons else 0
                        Text(
                            text = "$percentage%",
                            style = MaterialTheme.typography.displayLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { if (totalLessons > 0) completedCount.toFloat() / totalLessons else 0f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .padding(horizontal = 24.dp),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "$completedCount dari $totalLessons materi selesai",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Stats grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Streak",
                        value = "$currentStreak",
                        icon = Icons.Default.LocalFireDepartment,
                        color = Color(0xFFFF6D00),
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "Hari Belajar",
                        value = "$totalStudyDays",
                        icon = Icons.Default.CalendarMonth,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Quiz Diambil",
                        value = "$totalQuizzesTaken",
                        icon = Icons.Default.Quiz,
                        color = Color(0xFF7B1FA2),
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "Rata-rata Skor",
                        value = "${averageScore.toInt()}%",
                        icon = Icons.Default.TrendingUp,
                        color = GoldDark,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Level progress
            item {
                SectionHeader(title = "Progress Per Level")
            }

            items(viewModel.levels) { level ->
                val completedInLevel by viewModel.getCompletedCountByLevel(level.id)
                    .collectAsState(initial = 0)
                val totalInLevel = level.lessons.size
                val levelPercentage = if (totalInLevel > 0) (completedInLevel * 100) / totalInLevel else 0

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = level.icon,
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = level.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$levelPercentage%",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { if (totalInLevel > 0) completedInLevel.toFloat() / totalInLevel else 0f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "$completedInLevel/$totalInLevel materi",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Badges
            item {
                SectionHeader(title = "Badge Pencapaian")
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(viewModel.badges) { badge ->
                        val isLevelCompleted = { levelId: String ->
                            val level = viewModel.getLevelById(levelId)
                            level != null && level.lessons.isNotEmpty() && level.lessons.all { l ->
                                allProgress.any { it.lessonId == l.id && it.completed }
                            }
                        }
                        val isEarned = when (badge.requirement) {
                            "complete_pemula" -> isLevelCompleted("pemula")
                            "complete_menengah" -> isLevelCompleted("menengah")
                            "complete_lanjutan" -> isLevelCompleted("lanjutan")
                            "complete_mahir" -> isLevelCompleted("mahir")
                            "perfect_10" -> allQuizResults.count { it.score == 100 } >= 10
                            "streak_7" -> currentStreak >= 7
                            "complete_all" -> totalLessons > 0 && completedCount >= totalLessons
                            "bookmark_20" -> allBookmarks.size >= 20
                            else -> false
                        }
                        BadgeItem(badge = badge, isEarned = isEarned)
                    }
                }
            }

            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}
