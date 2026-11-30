package com.example.cli

fun main() {
    for (e in E.entries) {
        println("${e.ordinal} : ${e.name}, $e")
    }
    val i = 12
    E.entries[(i + 1) % E.entries.size]
    val e = runCatching { E.valueOf("E1") }
        .getOrDefault(E.E1)
}

enum class E {
    E1, E2;

    override fun toString(): String {
        return name.lowercase()
    }
}

enum class Level(val label: String, val delayMs: Int) {
    EASY("Легкий", 800),
    NORMAL("Звичайний", 400),
    ADVANCED("Просунутий", 200),
    HARD("Складний", 100);                    // крапка з комою — далі йдуть члени

    //    fun faster(): Level = if (this == HARD) HARD else entries[ordinal + 1]
    fun faster(): Level = when (this) {
        EASY     -> NORMAL
        NORMAL   -> ADVANCED
        ADVANCED -> HARD
        HARD     -> HARD
    }
}