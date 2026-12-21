package com.example.game.com.example.game.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.SudokuPuzzle
import com.example.game.ui.theme.SudokuColors
import com.example.game.util.SoundHelper
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun GameScreen(
    puzzle: SudokuPuzzle,
    soundEnabled: Boolean,
    soundHelper: SoundHelper,
    onBackToMenu: () -> Unit,
    onFinish: (Boolean, Int, Int, Int) -> Unit
) {
    val currentBoard = remember(puzzle.id) {
        mutableStateListOf<MutableList<Int>>().apply {
            puzzle.board.forEach { row -> add(row.toMutableList()) }
        }
    }
    var selectedRow by remember(puzzle.id) { mutableIntStateOf(-1) }
    var selectedCol by remember(puzzle.id) { mutableIntStateOf(-1) }
    var mistakes by remember(puzzle.id) { mutableIntStateOf(0) }
    var hintsLeft by remember(puzzle.id) { mutableIntStateOf(3) }
    var timeLeft by remember(puzzle.id) { mutableIntStateOf(puzzle.timeLimitSec) }
    var feedbackText by remember(puzzle.id) { mutableStateOf("") }
    var feedbackColor by remember(puzzle.id) { mutableStateOf(SudokuColors.InkSecondary) }

    LaunchedEffect(puzzle.id, timeLeft) {
        if (timeLeft > 0) {
            delay(1000L)
            timeLeft -= 1
        } else {
            onFinish(false, 0, puzzle.timeLimitSec, mistakes)
        }
    }

    fun checkCompleted(): Boolean {
        for (r in 0..8) {
            for (c in 0..8) {
                if (currentBoard[r][c] != puzzle.solution[r][c]) return false
            }
        }
        return true
    }

    fun inputNumber(num: Int) {
        if (selectedRow !in 0..8 || selectedCol !in 0..8) return
        if (puzzle.board[selectedRow][selectedCol] != 0) return

        val updatedRow = currentBoard[selectedRow].toMutableList()
        updatedRow[selectedCol] = num
        currentBoard[selectedRow] = updatedRow

        if (num == puzzle.solution[selectedRow][selectedCol]) {
            soundHelper.playCorrect(soundEnabled)
            feedbackText = listOf(
                "Mantap, pas banget!",
                "Cakep! Lanjut terus!",
                "Jitu! Instingmu tajam nih.",
                "Tepat sasaran!",
                "Keren, angka yang pas!"
            ).random()
            feedbackColor = SudokuColors.StatusSuccess

            if (checkCompleted()) {
                val timeUsed = puzzle.timeLimitSec - timeLeft
                val finalScore = (1000 + (timeLeft * 2) - (mistakes * 150)).coerceAtLeast(100)
                onFinish(true, finalScore, timeUsed, mistakes)
            }
        } else {
            soundHelper.playError(soundEnabled)
            mistakes += 1
            feedbackText = listOf(
                "Ups, meleset dikit!",
                "Waduh, belum pas nih!",
                "Eits, kurang tepat! Coba cek lagi.",
                "Hampir! Coba angka lain ya."
            ).random()
            feedbackColor = SudokuColors.StatusError

            if (mistakes >= 3) {
                val timeUsed = puzzle.timeLimitSec - timeLeft
                onFinish(false, 0, timeUsed, mistakes)
            }
        }
    }

    fun useHint() {
        if (hintsLeft <= 0) return

        var targetR = selectedRow
        var targetC = selectedCol
        if (targetR !in 0..8 || targetC !in 0..8 || currentBoard[targetR][targetC] == puzzle.solution[targetR][targetC]) {
            loop@ for (r in 0..8) {
                for (c in 0..8) {
                    if (currentBoard[r][c] != puzzle.solution[r][c]) {
                        targetR = r
                        targetC = c
                        break@loop
                    }
                }
            }
        }
        if (targetR in 0..8 && targetC in 0..8) {
            selectedRow = targetR
            selectedCol = targetC
            hintsLeft -= 1
            val correctVal = puzzle.solution[targetR][targetC]
            val updatedRow = currentBoard[targetR].toMutableList()
            updatedRow[targetC] = correctVal
            currentBoard[targetR] = updatedRow
            soundHelper.playCorrect(soundEnabled)

            if (checkCompleted()) {
                val timeUsed = puzzle.timeLimitSec - timeLeft
                val finalScore = (1000 + (timeLeft * 2) - (mistakes * 150)).coerceAtLeast(100)
                onFinish(true, finalScore, timeUsed, mistakes)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header Status
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = onBackToMenu,
                colors = ButtonDefaults.textButtonColors(contentColor = SudokuColors.InkPrimary)
            ) {
                Text("Menu", fontWeight = FontWeight.SemiBold)
            }
            Text(
                text = "${puzzle.title} (${puzzle.level})",
                fontWeight = FontWeight.Bold,
                color = SudokuColors.InkPrimary
            )
            val mins = timeLeft / 60
            val secs = timeLeft % 60
            Text(
                text = String.format(Locale.US, "%02d:%02d", mins, secs),
                fontWeight = FontWeight.ExtraBold,
                color = if (timeLeft < 30) SudokuColors.StatusError else SudokuColors.InkPrimary
            )
        }

        // Info Kesalahan & Hint
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Kesalahan: $mistakes / 3",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (mistakes > 0) SudokuColors.StatusError else SudokuColors.InkSecondary
            )
            Text(
                text = "Sisa Bantuan: $hintsLeft",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = SudokuColors.AccentPrimary
            )
        }

        // Banner Feedback Jawaban (Benar & Salah)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp),
            contentAlignment = Alignment.Center
        ) {
            if (feedbackText.isNotEmpty()) {
                Surface(
                    color = feedbackColor.copy(alpha = 0.10f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, feedbackColor.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = feedbackText,
                        color = feedbackColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 6.dp, horizontal = 8.dp)
                    )
                }
            }
        }

        // Papan Grid Sudoku 9x9
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .border(2.dp, SudokuColors.GridLineThick)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                for (r in 0..8) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        for (c in 0..8) {
                            val cellValue = currentBoard[r][c]
                            val isInitial = puzzle.board[r][c] != 0
                            val isSelected = (r == selectedRow && c == selectedCol)
                            val isSameBox = (selectedRow in 0..8 && selectedCol in 0..8) &&
                                    (r / 3 == selectedRow / 3 && c / 3 == selectedCol / 3)
                            val isRelated = (r == selectedRow || c == selectedCol || isSameBox)
                            val isWrong = !isInitial && cellValue != 0 && cellValue != puzzle.solution[r][c]

                            val bgColor = when {
                                isSelected -> SudokuColors.AccentSoft
                                isWrong -> SudokuColors.StatusErrorBg
                                isRelated -> SudokuColors.HighlightRelated
                                isInitial -> SudokuColors.SurfaceMuted
                                else -> SudokuColors.SurfaceCard
                            }

                            val textColor = when {
                                isInitial -> SudokuColors.InkPrimary
                                isWrong -> SudokuColors.StatusError
                                else -> SudokuColors.InkPen
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(bgColor)
                                    .drawBehind {
                                        val thin = 1.dp.toPx()
                                        val thick = 2.dp.toPx()
                                        val isBoxRight = (c + 1) % 3 == 0 && c != 8
                                        val isBoxBottom = (r + 1) % 3 == 0 && r != 8

                                        drawLine(
                                            color = if (isBoxRight) SudokuColors.GridLineThick else SudokuColors.GridLineThin,
                                            start = Offset(size.width, 0f),
                                            end = Offset(size.width, size.height),
                                            strokeWidth = if (isBoxRight) thick else thin
                                        )
                                        drawLine(
                                            color = if (isBoxBottom) SudokuColors.GridLineThick else SudokuColors.GridLineThin,
                                            start = Offset(0f, size.height),
                                            end = Offset(size.width, size.height),
                                            strokeWidth = if (isBoxBottom) thick else thin
                                        )
                                    }
                                    .clickable {
                                        selectedRow = r
                                        selectedCol = c
                                        soundHelper.playClick(soundEnabled)
                                    }
                            ) {
                                if (cellValue != 0) {
                                    Text(
                                        text = cellValue.toString(),
                                        fontSize = 18.sp,
                                        fontWeight = if (isInitial) FontWeight.Bold else FontWeight.SemiBold,
                                        color = textColor
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Kontrol Bantuan & Hapus
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { useHint() },
                enabled = hintsLeft > 0,
                modifier = Modifier.weight(1f),
                border = BorderStroke(1.dp, SudokuColors.AccentPrimary),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SudokuColors.SurfaceCard,
                    contentColor = SudokuColors.AccentPrimary
                )
            ) {
                Text("Bantuan ($hintsLeft)", fontWeight = FontWeight.SemiBold)
            }
            OutlinedButton(
                onClick = {
                    if (selectedRow in 0..8 && selectedCol in 0..8 && puzzle.board[selectedRow][selectedCol] == 0) {
                        val updatedRow = currentBoard[selectedRow].toMutableList()
                        updatedRow[selectedCol] = 0
                        currentBoard[selectedRow] = updatedRow
                        soundHelper.playClick(soundEnabled)
                    }
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SudokuColors.SurfaceCard,
                    contentColor = SudokuColors.InkPrimary
                )
            ) {
                Text("Hapus Sel", fontWeight = FontWeight.SemiBold)
            }
        }

        // Keypad Angka 1 - 9
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            for (n in 1..9) {
                Button(
                    onClick = { inputNumber(n) },
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SudokuColors.SurfaceCard,
                        contentColor = SudokuColors.InkPrimary
                    ),
                    border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                ) {
                    Text(n.toString(), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}