package com.example.cli.tictactoe.v1

import com.example.cli.tictactoe.v1.GameStatus.*

enum class CrossNoughtCell { CROSS, NOUGHT, EMPTY }

enum class Turn { CROSS_TURN, NOUGHT_TURN }

enum class GameStatus { CROSS_WON, NOUGHT_WON, DRAW, IN_PROGRESS }

// enum із полями та методами
enum class Level(val label: String, val delayMs: Int) {
    EASY("Легкий", 800),
    NORMAL("Звичайний", 400),
    HARD("Складний", 100);                        // крапка з комою — коли далі йдуть члени

    fun faster(): Level = if (this == HARD) HARD else entries[ordinal + 1]
}
// 0 1 2
// 3 4 5
// 6 7 8
val LINES = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
    listOf(0, 4, 8), listOf(2, 4, 6),
)

fun status(board: List<CrossNoughtCell>): GameStatus {
    for ((a, b, c) in LINES) {
        val x = board[a]
        if (x != CrossNoughtCell.EMPTY && x == board[b] && x == board[c]) {
            return if (x == CrossNoughtCell.CROSS) CROSS_WON else GameStatus.NOUGHT_WON
        }
    }
    return if (board.contains(CrossNoughtCell.EMPTY)) GameStatus.IN_PROGRESS else GameStatus.DRAW
}

fun title(s: GameStatus): String = when (s) {     // без else: усі варіанти перелічено
    CROSS_WON             -> "Виграли хрестики"
    NOUGHT_WON -> "Виграли нулики"
    DRAW -> "Нічия"
    IN_PROGRESS -> "Гра триває"
}

fun main() {
    println(CrossNoughtCell.entries)              // [CROSS, NOUGHT, EMPTY]
    println(Turn.NOUGHT_TURN.name)                // NOUGHT_TURN
    println(Turn.NOUGHT_TURN.ordinal)             // 1
    println(Turn.valueOf("CROSS_TURN"))           // CROSS_TURN

    println(Level.EASY.label)                     // Легкий
    println(Level.EASY.faster())                  // NORMAL
    println(Level.HARD.faster())                  // HARD

//    val x = CrossNoughtCell.CROSS
//    val o = CrossNoughtCell.NOUGHT
//    val e = CrossNoughtCell.EMPTY
    val (x, o, e) = CrossNoughtCell.entries
    val board = listOf(
        x, x, x,
        o, o, e,
        e, e, e,
    )
    println(title(status(board)))                 // Виграли хрестики
    println(title(status(List(9) { e })))         // Гра триває
}