package com.example.cli.tictactoe.v2

/*
Cell
├─> Empty
└─> Player
    ├─> Cross
    └─> Nought
GameStatus
├─> InProgress
├─> Draw
└─> Winner <─ Player <─ Cell
    ├─> Cross
    └─> Nought
*/

sealed interface Cell
sealed interface Player : Cell {
    fun opponent(): Player
}
sealed interface GameStatus
sealed interface Winner : GameStatus, Player      // переможець — і статус гри, і гравець

data object Cross : Cell, Player, Winner {
    override fun opponent(): Player = Nought
}

data object Nought : Cell, Player, Winner {
    override fun opponent(): Player = Cross
}

data object Empty : Cell
data object Draw : GameStatus
data object InProgress : GameStatus

val LINES = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
    listOf(0, 4, 8), listOf(2, 4, 6),
)

fun status(board: List<Cell>): GameStatus {
    for (line in LINES) {
        val (a, b, c) = line
        val x = board[a]
        if (x is Winner && x == board[b] && x == board[c]) return x      // smart cast: Cell → Winner → GameStatus
    }
    return if (board.contains(Empty)) InProgress else Draw
}

fun title(s: GameStatus): String = when (s) {     // вичерпний when: без else
    InProgress -> "Гра триває"
    Draw -> "Нічия"
    Cross -> "Виграли хрестики"
    Nought -> "Виграли нулики"
}

fun symbol(c: Cell): Char = when (c) {
    Cross -> 'X'
    Nought -> 'O'
    Empty -> '.'
}

// sealed + data class: події з даними (до цього прийому ще повернемось у модулі 9)
data class Position(val row: Int, val col: Int)

sealed interface Move {
    data class Place(val pos: Position) : Move
    data object Resign : Move
}

fun handle(m: Move): String = when (m) {
    is Move.Place -> "хід у (${m.pos.row}, ${m.pos.col})"
    Move.Resign -> "гравець здався"
}

fun main() {
    val board: List<Cell> = listOf(
        Cross, Nought, Empty,
        Nought, Cross, Empty,
        Empty, Empty, Cross,
    )
    board.map { symbol(it) }.joinToString("")             // XO.OX...X
        .chunked(3).forEach { println(it) }
    println(title(status(board)))                         // Виграли хрестики
    println(title(status(List(9) { Empty })))             // Гра триває

    println(Cross)                                        // Cross  (data object друкує своє ім’я)
    println(Cross.opponent())                             // Nought

    println(handle(Move.Place(Position(1, 2))))           // хід у (1, 2)
    println(handle(Move.Resign))                          // гравець здався
}