package com.example.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.FormulaSheetScreen
import com.example.ui.screens.GlobalSearchOverlay
import com.example.ui.screens.LongCasesScreen
import com.example.ui.screens.RapidBankScreen
import com.example.ui.screens.RapidDrillScreen
import com.example.ui.screens.TrapsAndBoardScreen
import com.example.ui.theme.ObsGynVivaTheme

private enum class AppDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    BANK("bank", "Bank", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook),
    DRILL("drill", "Drill", Icons.Filled.Bolt, Icons.Outlined.Bolt),
    CASES("cases", "Cases", Icons.Filled.Assignment, Icons.Outlined.Assignment),
    TRAPS("traps", "Board", Icons.Filled.Shield, Icons.Outlined.Shield),
    FORMULAS("formulas", "5-Min", Icons.Filled.Timer, Icons.Outlined.Timer)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObsGynApp(
    viewModel: StudyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val isDark = uiState.progress.darkModeOverride ?: systemDark

    ObsGynVivaTheme(darkTheme = isDark) {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        fun navigateToTab(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isExpandedWidth = maxWidth >= 840.dp
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = "ObsGyn Viva",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = { viewModel.setSearchActive(true) },
                                modifier = Modifier.testTag("top_search_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Search,
                                    contentDescription = "Search guide",
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            IconButton(
                                onClick = { viewModel.toggleDarkMode(isDark) },
                                modifier = Modifier.testTag("top_theme_btn")
                            ) {
                                Icon(
                                    imageVector = if (isDark) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                    contentDescription = if (isDark) "Switch to light mode" else "Switch to dark mode",
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background,
                            titleContentColor = MaterialTheme.colorScheme.primary
                        )
                    )
                },
                bottomBar = {
                    if (!useNavRail && !uiState.isSearchActive) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            AppDestination.entries.forEach { dest ->
                                val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTab(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag("nav_${dest.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavRail && !uiState.isSearchActive) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            AppDestination.entries.forEach { dest ->
                                val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToTab(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag("rail_${dest.route}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        NavHost(
                            navController = navController,
                            startDestination = AppDestination.BANK.route
                        ) {
                            composable(AppDestination.BANK.route) {
                                RapidBankScreen(
                                    uiState = uiState,
                                    isExpandedScreen = isExpandedWidth,
                                    onSelectBankFilter = viewModel::setBankFilter,
                                    onSelectChipFilter = viewModel::setTopicChipFilter,
                                    onSelectTopic = viewModel::selectTopic,
                                    onToggleBoxCard = viewModel::toggleBoxCard,
                                    onToggleMastered = viewModel::toggleMasteredQuestion,
                                    onToggleBookmark = viewModel::toggleBookmarkedQuestion,
                                    onToggleHideAnswers = viewModel::toggleHideAnswersInTopic,
                                    onRevealAnswer = viewModel::toggleRevealAnswerInTopic,
                                    onLaunchRapidDrill = {
                                        viewModel.setDrillExaminerFilter(null)
                                        navigateToTab(AppDestination.DRILL.route)
                                    }
                                )
                            }
                            composable(AppDestination.DRILL.route) {
                                RapidDrillScreen(
                                    uiState = uiState,
                                    onSelectDrillMode = viewModel::setDrillMode,
                                    onClearExaminerFilter = { viewModel.setDrillExaminerFilter(null) },
                                    onToggleReveal = viewModel::toggleDrillCardReveal,
                                    onGradeCard = viewModel::gradeDrillCard,
                                    onStepCard = viewModel::stepDrillCard,
                                    onToggleBookmark = viewModel::toggleBookmarkedQuestion
                                )
                            }
                            composable(AppDestination.CASES.route) {
                                LongCasesScreen(
                                    uiState = uiState,
                                    onSelectFilter = viewModel::setCasesDisciplineFilter,
                                    onToggleChecklistItem = viewModel::toggleChecklistItem
                                )
                            }
                            composable(AppDestination.TRAPS.route) {
                                TrapsAndBoardScreen(
                                    uiState = uiState,
                                    onToggleSafeTrap = viewModel::toggleSafeTrap,
                                    onDrillExaminer = { key ->
                                        viewModel.setDrillMode(DrillDeckMode.ALL)
                                        viewModel.setDrillExaminerFilter(key)
                                        navigateToTab(AppDestination.DRILL.route)
                                    }
                                )
                            }
                            composable(AppDestination.FORMULAS.route) {
                                FormulaSheetScreen(
                                    uiState = uiState,
                                    onToggleHideValues = viewModel::toggleHideFormulaValues,
                                    onRevealFormula = viewModel::toggleRevealFormula
                                )
                            }
                        }

                        if (uiState.isSearchActive) {
                            GlobalSearchOverlay(
                                uiState = uiState,
                                onQueryChange = viewModel::updateSearchQuery,
                                onClose = { viewModel.setSearchActive(false) },
                                onOpenTopic = { topicId ->
                                    viewModel.setSearchActive(false)
                                    viewModel.setBankFilter(BankFilter.ALL)
                                    viewModel.setTopicChipFilter(TopicChipFilter.ALL)
                                    viewModel.selectTopic(topicId)
                                    navigateToTab(AppDestination.BANK.route)
                                },
                                onToggleMastered = viewModel::toggleMasteredQuestion,
                                onToggleBookmark = viewModel::toggleBookmarkedQuestion
                            )
                        }
                    }
                }
            }
        }
    }
}
