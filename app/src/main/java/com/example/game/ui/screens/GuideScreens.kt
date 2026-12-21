package com.example.game.com.example.game.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.game.ui.theme.SudokuColors

@Composable
fun GuideScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Petunjuk Permainan",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = SudokuColors.InkPrimary
            )
            HorizontalDivider(color = SudokuColors.BorderSubtle)

            Text("1. Tujuan Utama", fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
            Text(
                text = "Isi seluruh kotak kosong pada papan 9x9 dengan angka 1 sampai 9.",
                fontSize = 14.sp,
                color = SudokuColors.InkSecondary
            )

            Text("2. Aturan Dasar Sudoku", fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
            Text(
                text = "• Setiap BARIS mendatar tidak boleh memiliki angka kembar.\n" +
                        "• Setiap KOLOM menurun tidak boleh memiliki angka kembar.\n" +
                        "• Setiap KOTAK SUB-GRID 3x3 (garis tebal) hanya boleh berisi angka 1–9 masing-masing satu kali.",
                fontSize = 14.sp,
                color = SudokuColors.InkSecondary
            )

            Text("3. Fitur & Sistem Penilaian", fontWeight = FontWeight.Bold, color = SudokuColors.InkPrimary)
            Text(
                text = "• Feedback Instan: Angka benar berwarna biru tinta, sedangkan angka salah berwarna merah terakota dengan peringatan langsung.\n" +
                        "• Bantuan (Hint): Tersedia 3x bantuan per tantangan untuk membuka otomatis sel yang sedang dipilih.\n" +
                        "• Batas Kesalahan & Waktu: Maksimal 3 kali salah input sebelum permainan berakhir.",
                fontSize = 14.sp,
                color = SudokuColors.InkSecondary
            )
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