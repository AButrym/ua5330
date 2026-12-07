package com.example.cli

enum class Enum1 { E1, E2 }

sealed interface EnumI1 {
    data object E1 : EnumI1
    data object E2 : EnumI1
}

fun main() {
    val o1: Enum1 = Enum1.E2
    val o2: EnumI1 = EnumI1.E2
}