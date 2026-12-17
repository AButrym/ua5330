package com.example.cli

import com.example.cli.CounterMode.*

enum class CounterMode {
    NEXT, RESET
}

fun makeCounter(): (CounterMode) -> Int {
    var count = 0
    return {
        when (it) {
            NEXT  -> ++count
            RESET -> {
                count = 0
                ++count
            }
        }
    }
}

fun main() {
    val c1 = makeCounter()
    val c1n = { c1(NEXT) }
    val c2 = makeCounter()
    println(c1n())
    println(c1n())
    println(c1n())
    println(c1(RESET))
    println(c1(NEXT))
    println(c1(NEXT))
    println(c2(NEXT))
    println(c2(NEXT))
}