package com.example.game

data class SudokuPuzzle(
    val id: Int,
    val title: String,
    val level: String, // "Mudah", "Sedang", "Sulit"
    val timeLimitSec: Int,
    val board: List<List<Int>>,
    val solution: List<List<Int>>
)

object SudokuRepository {
    val puzzles = listOf(
        SudokuPuzzle(
            id = 1, title = "Tantangan 1", level = "Mudah", timeLimitSec = 300,
            board = listOf(
                listOf(5, 3, 0, 0, 7, 0, 0, 0, 0),
                listOf(6, 0, 0, 1, 9, 5, 0, 0, 0),
                listOf(0, 9, 8, 0, 0, 0, 0, 6, 0),
                listOf(8, 0, 0, 0, 6, 0, 0, 0, 3),
                listOf(4, 0, 0, 8, 0, 3, 0, 0, 1),
                listOf(7, 0, 0, 0, 2, 0, 0, 0, 6),
                listOf(0, 6, 0, 0, 0, 0, 2, 8, 0),
                listOf(0, 0, 0, 4, 1, 9, 0, 0, 5),
                listOf(0, 0, 0, 0, 8, 0, 0, 7, 9)
            ),
            solution = listOf(
                listOf(5, 3, 4, 6, 7, 8, 9, 1, 2),
                listOf(6, 7, 2, 1, 9, 5, 3, 4, 8),
                listOf(1, 9, 8, 3, 4, 2, 5, 6, 7),
                listOf(8, 5, 9, 7, 6, 1, 4, 2, 3),
                listOf(4, 2, 6, 8, 5, 3, 7, 9, 1),
                listOf(7, 1, 3, 9, 2, 4, 8, 5, 6),
                listOf(9, 6, 1, 5, 3, 7, 2, 8, 4),
                listOf(2, 8, 7, 4, 1, 9, 6, 3, 5),
                listOf(3, 4, 5, 2, 8, 6, 1, 7, 9)
            )
        ),
        SudokuPuzzle(
            id = 2, title = "Tantangan 2", level = "Mudah", timeLimitSec = 300,
            board = listOf(
                listOf(0, 2, 0, 6, 0, 8, 0, 0, 0),
                listOf(5, 8, 0, 0, 0, 9, 7, 0, 0),
                listOf(0, 0, 0, 0, 4, 0, 0, 0, 0),
                listOf(3, 7, 0, 0, 0, 0, 5, 0, 0),
                listOf(6, 0, 0, 0, 0, 0, 0, 0, 4),
                listOf(0, 0, 8, 0, 0, 0, 0, 1, 3),
                listOf(0, 0, 0, 0, 2, 0, 0, 0, 0),
                listOf(0, 0, 9, 8, 0, 0, 0, 3, 6),
                listOf(0, 0, 0, 3, 0, 6, 0, 9, 0)
            ),
            solution = listOf(
                listOf(1, 2, 3, 6, 7, 8, 9, 4, 5),
                listOf(5, 8, 4, 2, 3, 9, 7, 6, 1),
                listOf(9, 6, 7, 1, 4, 5, 3, 2, 8),
                listOf(3, 7, 2, 4, 6, 1, 5, 8, 9),
                listOf(6, 9, 1, 5, 8, 3, 2, 7, 4),
                listOf(4, 5, 8, 7, 9, 2, 6, 1, 3),
                listOf(8, 3, 6, 9, 2, 4, 1, 5, 7),
                listOf(2, 1, 9, 8, 5, 7, 4, 3, 6),
                listOf(7, 4, 5, 3, 1, 6, 8, 9, 2)
            )
        ),
        SudokuPuzzle(
            id = 3, title = "Tantangan 3", level = "Mudah", timeLimitSec = 300,
            board = listOf(
                listOf(0, 0, 0, 2, 6, 0, 7, 0, 1),
                listOf(6, 8, 0, 0, 7, 0, 0, 9, 0),
                listOf(1, 9, 0, 0, 0, 4, 5, 0, 0),
                listOf(8, 2, 0, 1, 0, 0, 0, 4, 0),
                listOf(0, 0, 4, 6, 0, 2, 9, 0, 0),
                listOf(0, 5, 0, 0, 0, 3, 0, 2, 8),
                listOf(0, 0, 9, 3, 0, 0, 0, 7, 4),
                listOf(0, 4, 0, 0, 5, 0, 0, 3, 6),
                listOf(7, 0, 3, 0, 1, 8, 0, 0, 0)
            ),
            solution = listOf(
                listOf(4, 3, 5, 2, 6, 9, 7, 8, 1),
                listOf(6, 8, 2, 5, 7, 1, 4, 9, 3),
                listOf(1, 9, 7, 8, 3, 4, 5, 6, 2),
                listOf(8, 2, 6, 1, 9, 5, 3, 4, 7),
                listOf(3, 7, 4, 6, 8, 2, 9, 1, 5),
                listOf(9, 5, 1, 7, 4, 3, 6, 2, 8),
                listOf(5, 1, 9, 3, 2, 6, 8, 7, 4),
                listOf(2, 4, 8, 9, 5, 7, 1, 3, 6),
                listOf(7, 6, 3, 4, 1, 8, 2, 5, 9)
            )
        ),
        SudokuPuzzle(
            id = 4, title = "Tantangan 4", level = "Mudah", timeLimitSec = 300,
            board = listOf(
                listOf(2, 0, 0, 3, 0, 0, 0, 0, 0),
                listOf(8, 0, 4, 0, 6, 2, 0, 0, 3),
                listOf(0, 1, 3, 8, 0, 0, 2, 0, 0),
                listOf(0, 0, 0, 0, 2, 0, 3, 9, 0),
                listOf(5, 0, 7, 0, 0, 0, 6, 2, 1),
                listOf(0, 3, 2, 0, 0, 6, 0, 0, 0),
                listOf(0, 2, 0, 0, 0, 9, 1, 4, 0),
                listOf(6, 0, 1, 2, 5, 0, 8, 0, 9),
                listOf(0, 0, 0, 0, 0, 1, 0, 0, 2)
            ),
            solution = listOf(
                listOf(2, 7, 6, 3, 1, 4, 9, 5, 8),
                listOf(8, 5, 4, 9, 6, 2, 7, 1, 3),
                listOf(9, 1, 3, 8, 7, 5, 2, 6, 4),
                listOf(4, 6, 8, 1, 2, 7, 3, 9, 5),
                listOf(5, 9, 7, 4, 3, 8, 6, 2, 1),
                listOf(1, 3, 2, 5, 9, 6, 4, 8, 7),
                listOf(3, 2, 5, 7, 8, 9, 1, 4, 6),
                listOf(6, 4, 1, 2, 5, 3, 8, 7, 9),
                listOf(7, 8, 9, 6, 4, 1, 5, 3, 2)
            )
        ),
        SudokuPuzzle(
            id = 5, title = "Tantangan 5", level = "Sedang", timeLimitSec = 420,
            board = listOf(
                listOf(0, 0, 0, 6, 0, 0, 4, 0, 0),
                listOf(7, 0, 0, 0, 0, 3, 6, 0, 0),
                listOf(0, 0, 0, 0, 9, 1, 0, 8, 0),
                listOf(0, 0, 0, 0, 0, 0, 0, 0, 0),
                listOf(0, 5, 0, 1, 8, 0, 0, 0, 3),
                listOf(0, 0, 0, 3, 0, 6, 0, 4, 5),
                listOf(0, 4, 0, 2, 0, 0, 0, 6, 0),
                listOf(9, 0, 3, 0, 0, 0, 0, 0, 0),
                listOf(0, 2, 0, 0, 0, 0, 1, 0, 0)
            ),
            solution = listOf(
                listOf(5, 8, 1, 6, 7, 2, 4, 3, 9),
                listOf(7, 9, 2, 8, 4, 3, 6, 5, 1),
                listOf(3, 6, 4, 5, 9, 1, 7, 8, 2),
                listOf(4, 3, 8, 9, 5, 7, 2, 1, 6),
                listOf(2, 5, 6, 1, 8, 4, 9, 7, 3),
                listOf(1, 7, 9, 3, 2, 6, 8, 4, 5),
                listOf(8, 4, 5, 2, 1, 9, 3, 6, 7),
                listOf(9, 1, 3, 7, 6, 8, 5, 2, 4),
                listOf(6, 2, 7, 4, 3, 5, 1, 9, 8)
            )
        ),
        SudokuPuzzle(
            id = 6, title = "Tantangan 6", level = "Sedang", timeLimitSec = 420,
            board = listOf(
                listOf(0, 0, 3, 0, 2, 0, 6, 0, 0),
                listOf(9, 0, 0, 3, 0, 5, 0, 0, 1),
                listOf(0, 0, 1, 8, 0, 6, 4, 0, 0),
                listOf(0, 0, 8, 1, 0, 2, 9, 0, 0),
                listOf(7, 0, 0, 0, 0, 0, 0, 0, 8),
                listOf(0, 0, 6, 7, 0, 8, 2, 0, 0),
                listOf(0, 0, 2, 6, 0, 9, 5, 0, 0),
                listOf(8, 0, 0, 2, 0, 3, 0, 0, 9),
                listOf(0, 0, 5, 0, 1, 0, 3, 0, 0)
            ),
            solution = listOf(
                listOf(4, 8, 3, 9, 2, 1, 6, 5, 7),
                listOf(9, 6, 7, 3, 4, 5, 8, 2, 1),
                listOf(2, 5, 1, 8, 7, 6, 4, 9, 3),
                listOf(5, 4, 8, 1, 3, 2, 9, 7, 6),
                listOf(7, 2, 9, 5, 6, 4, 1, 3, 8),
                listOf(1, 3, 6, 7, 9, 8, 2, 4, 5),
                listOf(3, 7, 2, 6, 8, 9, 5, 1, 4),
                listOf(8, 1, 4, 2, 5, 3, 7, 6, 9),
                listOf(6, 9, 5, 4, 1, 7, 3, 8, 2)
            )
        ),
        SudokuPuzzle(
            id = 7, title = "Tantangan 7", level = "Sedang", timeLimitSec = 420,
            board = listOf(
                listOf(4, 0, 0, 0, 0, 0, 8, 0, 5),
                listOf(0, 3, 0, 0, 0, 0, 0, 0, 0),
                listOf(0, 0, 0, 7, 0, 0, 0, 0, 0),
                listOf(0, 2, 0, 0, 0, 0, 0, 6, 0),
                listOf(0, 0, 0, 0, 8, 0, 4, 0, 0),
                listOf(0, 0, 0, 0, 1, 0, 0, 0, 0),
                listOf(0, 0, 0, 6, 0, 3, 0, 7, 0),
                listOf(5, 0, 0, 2, 0, 0, 0, 0, 0),
                listOf(1, 0, 4, 0, 0, 0, 0, 0, 0)
            ),
            solution = listOf(
                listOf(4, 1, 7, 3, 6, 9, 8, 2, 5),
                listOf(6, 3, 2, 1, 5, 8, 9, 4, 7),
                listOf(9, 5, 8, 7, 2, 4, 3, 1, 6),
                listOf(8, 2, 5, 4, 3, 7, 1, 6, 9),
                listOf(7, 9, 1, 5, 8, 6, 4, 3, 2),
                listOf(3, 4, 6, 9, 1, 2, 7, 5, 8),
                listOf(2, 8, 9, 6, 4, 3, 5, 7, 1),
                listOf(5, 7, 3, 2, 9, 1, 6, 8, 4),
                listOf(1, 6, 4, 8, 7, 5, 2, 9, 3)
            )
        ),
        SudokuPuzzle(
            id = 8, title = "Tantangan 8", level = "Sulit", timeLimitSec = 600,
            board = listOf(
                listOf(0, 0, 0, 0, 0, 0, 0, 0, 0),
                listOf(0, 0, 0, 0, 0, 3, 0, 8, 5),
                listOf(0, 0, 1, 0, 2, 0, 0, 0, 0),
                listOf(0, 0, 0, 5, 0, 7, 0, 0, 0),
                listOf(0, 0, 4, 0, 0, 0, 1, 0, 0),
                listOf(0, 9, 0, 0, 0, 0, 0, 0, 0),
                listOf(5, 0, 0, 0, 0, 0, 0, 7, 3),
                listOf(0, 0, 2, 0, 1, 0, 0, 0, 0),
                listOf(0, 0, 0, 0, 4, 0, 0, 0, 9)
            ),
            solution = listOf(
                listOf(9, 8, 7, 6, 5, 4, 3, 2, 1),
                listOf(2, 4, 6, 1, 7, 3, 9, 8, 5),
                listOf(3, 5, 1, 9, 2, 8, 7, 4, 6),
                listOf(1, 2, 8, 5, 3, 7, 6, 9, 4),
                listOf(6, 3, 4, 8, 9, 2, 1, 5, 7),
                listOf(7, 9, 5, 4, 6, 1, 8, 3, 2),
                listOf(5, 1, 9, 2, 8, 6, 4, 7, 3),
                listOf(4, 7, 2, 3, 1, 9, 5, 6, 8),
                listOf(8, 6, 3, 7, 4, 5, 2, 1, 9)
            )
        ),
        SudokuPuzzle(
            id = 9, title = "Tantangan 9", level = "Sulit", timeLimitSec = 600,
            board = listOf(
                listOf(8, 0, 0, 0, 0, 0, 0, 0, 0),
                listOf(0, 0, 3, 6, 0, 0, 0, 0, 0),
                listOf(0, 7, 0, 0, 9, 0, 2, 0, 0),
                listOf(0, 5, 0, 0, 0, 7, 0, 0, 0),
                listOf(0, 0, 0, 0, 4, 5, 7, 0, 0),
                listOf(0, 0, 0, 1, 0, 0, 0, 3, 0),
                listOf(0, 0, 1, 0, 0, 0, 0, 6, 8),
                listOf(0, 0, 8, 5, 0, 0, 0, 1, 0),
                listOf(0, 9, 0, 0, 0, 0, 4, 0, 0)
            ),
            solution = listOf(
                listOf(8, 1, 2, 7, 5, 3, 6, 4, 9),
                listOf(9, 4, 3, 6, 8, 2, 1, 7, 5),
                listOf(6, 7, 5, 4, 9, 1, 2, 8, 3),
                listOf(1, 5, 4, 2, 3, 7, 8, 9, 6),
                listOf(3, 6, 9, 8, 4, 5, 7, 2, 1),
                listOf(2, 8, 7, 1, 6, 9, 5, 3, 4),
                listOf(5, 2, 1, 9, 7, 4, 3, 6, 8),
                listOf(4, 3, 8, 5, 2, 6, 9, 1, 7),
                listOf(7, 9, 6, 3, 1, 8, 4, 5, 2)
            )
        ),
        SudokuPuzzle(
            id = 10, title = "Tantangan 10", level = "Sulit", timeLimitSec = 600,
            board = listOf(
                listOf(0, 2, 0, 0, 0, 0, 0, 0, 0),
                listOf(0, 0, 0, 6, 0, 0, 0, 0, 3),
                listOf(0, 7, 4, 0, 8, 0, 0, 0, 0),
                listOf(0, 0, 0, 0, 0, 3, 0, 0, 2),
                listOf(0, 8, 0, 0, 4, 0, 0, 1, 0),
                listOf(6, 0, 0, 5, 0, 0, 0, 0, 0),
                listOf(0, 0, 0, 0, 1, 0, 7, 8, 0),
                listOf(5, 0, 0, 0, 0, 9, 0, 0, 0),
                listOf(0, 0, 0, 0, 0, 0, 0, 4, 0)
            ),
            solution = listOf(
                listOf(1, 2, 6, 4, 3, 7, 9, 5, 8),
                listOf(8, 9, 5, 6, 2, 1, 4, 7, 3),
                listOf(3, 7, 4, 9, 8, 5, 1, 2, 6),
                listOf(4, 5, 7, 1, 9, 3, 8, 6, 2),
                listOf(9, 8, 3, 2, 4, 6, 5, 1, 7),
                listOf(6, 1, 2, 5, 7, 8, 3, 9, 4),
                listOf(2, 6, 9, 3, 1, 4, 7, 8, 5),
                listOf(5, 4, 8, 7, 6, 9, 2, 3, 1),
                listOf(7, 3, 1, 8, 5, 2, 6, 4, 9)
            )
        )
    )
}