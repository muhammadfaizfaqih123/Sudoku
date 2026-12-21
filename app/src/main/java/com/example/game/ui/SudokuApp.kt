package com.example.game.com.example.game.ui

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.game.SudokuRepository
import com.example.game.com.example.game.ui.screens.GameScreen
import com.example.game.com.example.game.ui.screens.GuideScreen
import com.example.game.com.example.game.ui.screens.MenuScreen
import com.example.game.com.example.game.ui.screens.RankingScreen
import com.example.game.com.example.game.ui.screens.ResultScreen
import com.example.game.ui.theme.SudokuColors
import com.example.game.util.SoundHelper

enum class Screen { MENU, GUIDE, GAME, RESULT, RANKING }

@Composable
fun SudokuApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("sudoku_prefs", Context.MODE_PRIVATE) }
    val soundHelper = remember { SoundHelper() }

    DisposableEffect(soundHelper) {
        onDispose { soundHelper.release() }
    }

    var currentScreen by remember { mutableStateOf(Screen.MENU) }
    var selectedLevel by remember { mutableStateOf("Semua") }
    var activePuzzle by remember { mutableStateOf(SudokuRepository.puzzles.first()) }
    var soundEnabled by remember { mutableStateOf(true) }

    var lastScore by remember { mutableIntStateOf(0) }
    var lastTimeUsed by remember { mutableIntStateOf(0) }
    var lastMistakes by remember { mutableIntStateOf(0) }
    var isWin by remember { mutableStateOf(true) }

    // Tombol/gesture kembali HP mengembalikan ke MENU, kecuali saat sudah di MENU (keluar aplikasi)
    BackHandler(enabled = currentScreen != Screen.MENU) {
        soundHelper.playClick(soundEnabled)
        currentScreen = Screen.MENU
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = SudokuColors.BackgroundPaper
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(SudokuColors.BackgroundPaper)
        ) {
            when (currentScreen) {
                Screen.MENU -> MenuScreen(
                    selectedLevel = selectedLevel,
                    onLevelChange = {
                        soundHelper.playClick(soundEnabled)
                        selectedLevel = it
                    },
                    soundEnabled = soundEnabled,
                    onToggleSound = { soundEnabled = !soundEnabled },
                    prefs = prefs,
                    onStartPuzzle = { puzzle ->
                        soundHelper.playClick(soundEnabled)
                        activePuzzle = puzzle
                        currentScreen = Screen.GAME
                    },
                    onOpenGuide = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.GUIDE
                    },
                    onOpenRanking = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.RANKING
                    }
                )

                Screen.GUIDE -> GuideScreen(
                    onBack = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.MENU
                    }
                )

                Screen.RANKING -> RankingScreen(
                    prefs = prefs,
                    onBack = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.MENU
                    }
                )

                Screen.GAME -> GameScreen(
                    puzzle = activePuzzle,
                    soundEnabled = soundEnabled,
                    soundHelper = soundHelper,
                    onBackToMenu = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.MENU
                    },
                    onFinish = { won, score, timeUsed, mistakes ->
                        isWin = won
                        lastScore = score
                        lastTimeUsed = timeUsed
                        lastMistakes = mistakes
                        if (won) {
                            soundHelper.playWin(soundEnabled)
                            val prevBest = prefs.getInt("best_score_${activePuzzle.id}", 0)
                            if (score > prevBest) {
                                prefs.edit().putInt("best_score_${activePuzzle.id}", score).apply()
                            }
                        } else {
                            soundHelper.playError(soundEnabled)
                        }
                        currentScreen = Screen.RESULT
                    }
                )

                Screen.RESULT -> ResultScreen(
                    puzzle = activePuzzle,
                    isWin = isWin,
                    score = lastScore,
                    timeUsed = lastTimeUsed,
                    mistakes = lastMistakes,
                    onRetry = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.GAME
                    },
                    onNextPuzzle = {
                        soundHelper.playClick(soundEnabled)
                        val nextIdx =
                            SudokuRepository.puzzles.indexOfFirst { it.id == activePuzzle.id } + 1
                        if (nextIdx < SudokuRepository.puzzles.size) {
                            activePuzzle = SudokuRepository.puzzles[nextIdx]
                            currentScreen = Screen.GAME
                        } else {
                            currentScreen = Screen.MENU
                        }
                    },
                    onBackToMenu = {
                        soundHelper.playClick(soundEnabled)
                        currentScreen = Screen.MENU
                    }
                )
            }
        }
    }
}