package com.example.game.com.example.game.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.SudokuPuzzle
import com.example.game.SudokuRepository
import com.example.game.ui.theme.SudokuColors

@Composable
fun ResultScreen(
    puzzle: SudokuPuzzle,
    isWin: Boolean,
    score: Int,
    timeUsed: Int,
    mistakes: Int,
    onRetry: () -> Unit,
    onNextPuzzle: () -> Unit,
    onBackToMenu: () -> Unit
) {
    val currentIdx = SudokuRepository.puzzles.indexOfFirst { it.id == puzzle.id }
    val hasNextPuzzle = currentIdx != -1 && currentIdx + 1 < SudokuRepository.puzzles.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isWin) "TANTANGAN SELESAI!" else "YAH, WAKTU HABIS / NYAWA MENTOK!",
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            color = if (isWin) SudokuColors.StatusSuccess else SudokuColors.StatusError
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (isWin) "Mantap! Kamu sukses menaklukkan ${puzzle.title}!"
            else "Jangan menyerah, yuk coba pecahkan lagi!",
            textAlign = TextAlign.Center,
            color = SudokuColors.InkSecondary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SudokuColors.SurfaceCard),
            border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Tingkat Kesulitan:", color = SudokuColors.InkSecondary)
                    Text(puzzle.level, fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Waktu Terpakai:", color = SudokuColors.InkSecondary)
                    Text("${timeUsed / 60}m ${timeUsed % 60}d", fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Jumlah Kesalahan:", color = SudokuColors.InkSecondary)
                    Text("$mistakes / 3", fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
                }
                HorizontalDivider(color = SudokuColors.BorderSubtle)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Skor Akhir:", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
                    Text(
                        text = "$score Poin",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SudokuColors.AccentPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (isWin && hasNextPuzzle) {
            val nextTitle = SudokuRepository.puzzles[currentIdx + 1].title
            Button(
                onClick = onNextPuzzle,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SudokuColors.AccentPrimary,
                    contentColor = Color.White
                )
            ) {
                Text("Lanjut ke $nextTitle")
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        OutlinedButton(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, SudokuColors.BorderSubtle),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = SudokuColors.SurfaceCard,
                contentColor = SudokuColors.InkPrimary
            )
        ) {
            Text("Ulangi Tantangan Ini")
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(
            onClick = onBackToMenu,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.textButtonColors(contentColor = SudokuColors.InkSecondary)
        ) {
            Text("Kembali ke Menu Utama")
        }
    }
}