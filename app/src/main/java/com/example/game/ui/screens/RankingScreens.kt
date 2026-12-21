package com.example.game.com.example.game.ui.screens

import android.content.SharedPreferences
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.SudokuRepository
import com.example.game.ui.theme.SudokuColors

@Composable
fun RankingScreen(prefs: SharedPreferences, onBack: () -> Unit) {
    val records = SudokuRepository.puzzles.map { puzzle ->
        puzzle to prefs.getInt("best_score_${puzzle.id}", 0)
    }.sortedByDescending { it.second }

    val totalScore = records.sumOf { it.second }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Peringkat & Rekor Skor",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = SudokuColors.InkPrimary
        )
        Text(
            text = "Total Akumulasi Skor: $totalScore Poin",
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            color = SudokuColors.AccentPrimary,
            modifier = Modifier.padding(vertical = 6.dp)
        )
        HorizontalDivider(color = SudokuColors.BorderSubtle)
        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(records) { (puzzle, score) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = SudokuColors.SurfaceCard),
                    border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${puzzle.title} (${puzzle.level})",
                            fontWeight = FontWeight.Medium,
                            color = SudokuColors.InkPrimary
                        )
                        Text(
                            text = if (score > 0) "$score pts" else "Belum selesai",
                            fontWeight = FontWeight.Bold,
                            color = if (score > 0) SudokuColors.StatusSuccess else SudokuColors.InkSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = SudokuColors.AccentPrimary,
                contentColor = Color.White
            )
        ) {
            Text("Kembali ke Menu Utama")
        }
    }
}