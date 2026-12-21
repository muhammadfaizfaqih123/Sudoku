package com.example.game.com.example.game.ui.screens

import android.content.SharedPreferences
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.SudokuPuzzle
import com.example.game.SudokuRepository
import com.example.game.ui.theme.SudokuColors

@Composable
fun MenuScreen(
    selectedLevel: String,
    onLevelChange: (String) -> Unit,
    soundEnabled: Boolean,
    onToggleSound: () -> Unit,
    prefs: SharedPreferences,
    onStartPuzzle: (SudokuPuzzle) -> Unit,
    onOpenGuide: () -> Unit,
    onOpenRanking: () -> Unit
) {
    val levels = listOf("Semua", "Mudah", "Sedang", "Sulit")
    val filteredPuzzles = remember(selectedLevel) {
        if (selectedLevel == "Semua") SudokuRepository.puzzles
        else SudokuRepository.puzzles.filter { it.level == selectedLevel }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SUDOKU",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp,
                color = SudokuColors.InkPrimary
            )
            OutlinedButton(
                onClick = onToggleSound,
                border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SudokuColors.SurfaceCard,
                    contentColor = SudokuColors.InkPrimary
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(if (soundEnabled) "Suara: ON" else "Suara: OFF", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(
                onClick = onOpenGuide,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = SudokuColors.SurfaceMuted,
                    contentColor = SudokuColors.InkPrimary
                )
            ) {
                Text("Petunjuk Main", fontWeight = FontWeight.SemiBold)
            }
            FilledTonalButton(
                onClick = onOpenRanking,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = SudokuColors.SurfaceMuted,
                    contentColor = SudokuColors.InkPrimary
                )
            ) {
                Text("Peringkat Skor", fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Pilih Tingkat Kesulitan",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = SudokuColors.InkPrimary
        )
        Spacer(modifier = Modifier.height(6.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            levels.forEach { lvl ->
                val isSelected = selectedLevel == lvl
                FilterChip(
                    selected = isSelected,
                    onClick = { onLevelChange(lvl) },
                    label = { Text(lvl, fontSize = 12.sp, fontWeight = FontWeight.Medium) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SudokuColors.AccentPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = SudokuColors.SurfaceCard,
                        labelColor = SudokuColors.InkPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(filteredPuzzles) { puzzle ->
                val bestScore = prefs.getInt("best_score_${puzzle.id}", 0)
                val badgeColor = when (puzzle.level) {
                    "Mudah" -> SudokuColors.StatusSuccess
                    "Sedang" -> SudokuColors.StatusWarning
                    else -> SudokuColors.StatusError
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onStartPuzzle(puzzle) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SudokuColors.SurfaceCard),
                    border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(14.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = puzzle.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = SudokuColors.InkPrimary
                            )
                            Text(
                                text = "Batas Waktu: ${puzzle.timeLimitSec / 60} Menit • Rekor: $bestScore",
                                fontSize = 12.sp,
                                color = SudokuColors.InkSecondary
                            )
                        }
                        Surface(
                            color = badgeColor.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = puzzle.level,
                                color = badgeColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}