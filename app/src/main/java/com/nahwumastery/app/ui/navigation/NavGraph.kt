package com.nahwumastery.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.nahwumastery.app.ui.screens.home.HomeScreen
import com.nahwumastery.app.ui.screens.bookmarks.BookmarksScreen
import com.nahwumastery.app.ui.screens.materi.LessonDetailScreen
import com.nahwumastery.app.ui.screens.materi.MateriScreen
import com.nahwumastery.app.ui.screens.notes.NotesScreen
import com.nahwumastery.app.ui.screens.profile.ProfileScreen
import com.nahwumastery.app.ui.screens.progress.ProgressScreen
import com.nahwumastery.app.ui.screens.quiz.QuizScreen
import com.nahwumastery.app.ui.screens.splash.SplashScreen
import com.nahwumastery.app.ui.theme.SystemBarIcons
import com.nahwumastery.app.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Materi : Screen("materi")
    data object Level : Screen("level/{levelId}") {
        fun createRoute(levelId: String) = "level/$levelId"
    }
    data object Search : Screen("search")
    data object LessonDetail : Screen("lesson/{lessonId}") {
        fun createRoute(lessonId: String) = "lesson/$lessonId"
    }
    data object Quiz : Screen("quiz/{lessonId}") {
        fun createRoute(lessonId: String) = "quiz/$lessonId"
    }
    data object Progress : Screen("progress")
    data object Profile : Screen("profile")
    data object Bookmarks : Screen("bookmarks")
    data object Notes : Screen("notes")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem(Screen.Materi, "Materi", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    BottomNavItem(Screen.Progress, "Progress", Icons.Filled.BarChart, Icons.Outlined.BarChart),
    BottomNavItem(Screen.Profile, "Profil", Icons.Filled.Person, Icons.Outlined.Person),
)

@Composable
fun NahwuNavGraph(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Level and search pages belong to the Materi tab
    val currentTab = when (currentRoute) {
        Screen.Level.route, Screen.Search.route -> Screen.Materi.route
        else -> currentRoute
    }
    val showBottomBar = bottomNavItems.any { it.screen.route == currentTab }

    // Splash is removed from the back stack, so tabs are anchored on Home
    val navigateToTab: (String) -> Unit = { route ->
        if (route == Screen.Home.route) {
            navController.popBackStack(Screen.Home.route, inclusive = false, saveState = true)
        } else {
            navController.navigate(route) {
                popUpTo(Screen.Home.route) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val isSplash = currentRoute == null || currentRoute == Screen.Splash.route
    SystemBarIcons(
        darkStatusIcons = !isDarkMode && !isSplash,
        darkNavigationIcons = !isDarkMode && !isSplash
    )

    Scaffold(
        // Each screen handles the system bars itself
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val isSelected = currentTab == item.screen.route
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { navigateToTab(item.screen.route) },
                            icon = {
                                Icon(
                                    if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onLevelClick = { levelId ->
                        navController.navigate(Screen.Level.createRoute(levelId))
                    },
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    },
                    onSearchClick = {
                        navController.navigate(Screen.Search.route)
                    },
                    onQuizClick = {
                        val progress = viewModel.allProgress.value
                        val lastAccessed = progress.maxByOrNull { it.lastAccessed }
                        val lessonId = lastAccessed?.lessonId
                            ?: viewModel.levels.firstOrNull()?.lessons?.firstOrNull()?.id
                        if (lessonId != null) {
                            navController.navigate(Screen.Quiz.createRoute(lessonId))
                        }
                    },
                    onBookmarksClick = {
                        navController.navigate(Screen.Bookmarks.route)
                    },
                    onProgressClick = {
                        navigateToTab(Screen.Progress.route)
                    }
                )
            }

            composable(Screen.Materi.route) {
                MateriScreen(
                    viewModel = viewModel,
                    levelId = null,
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.Search.route) {
                MateriScreen(
                    viewModel = viewModel,
                    levelId = null,
                    startInSearch = true,
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.Level.route,
                arguments = listOf(
                    navArgument("levelId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val levelId = backStackEntry.arguments?.getString("levelId")
                MateriScreen(
                    viewModel = viewModel,
                    levelId = levelId,
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.LessonDetail.route,
                arguments = listOf(
                    navArgument("lessonId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val lessonId = backStackEntry.arguments?.getString("lessonId") ?: return@composable
                LessonDetailScreen(
                    viewModel = viewModel,
                    lessonId = lessonId,
                    onBackClick = { navController.popBackStack() },
                    onQuizClick = { id ->
                        navController.navigate(Screen.Quiz.createRoute(id))
                    }
                )
            }

            composable(
                route = Screen.Quiz.route,
                arguments = listOf(
                    navArgument("lessonId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val lessonId = backStackEntry.arguments?.getString("lessonId") ?: return@composable
                QuizScreen(
                    viewModel = viewModel,
                    lessonId = lessonId,
                    onBackClick = { navController.popBackStack() },
                    onFinish = { navController.popBackStack() }
                )
            }

            composable(Screen.Progress.route) {
                ProgressScreen(viewModel = viewModel)
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    viewModel = viewModel,
                    onBookmarksClick = {
                        navController.navigate(Screen.Bookmarks.route)
                    },
                    onNotesClick = {
                        navController.navigate(Screen.Notes.route)
                    },
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    }
                )
            }

            composable(Screen.Bookmarks.route) {
                BookmarksScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() },
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    }
                )
            }

            composable(Screen.Notes.route) {
                NotesScreen(
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
