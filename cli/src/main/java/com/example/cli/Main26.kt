package com.example.cli

fun main() {
    val fromFor = mutableListOf<() -> Int>()
    for (i in 1..3) fromFor.add { i }
    val res1 = fromFor.map { it() }            // [1, 2, 3]
    println(res1)

    val fromWhile = mutableListOf<() -> Int>()
    var j = 1
    while (j <= 3) {
        fromWhile.add { j }
        j++
    }
    val res2 = fromWhile.map { it() }          // [4, 4, 4]
    println(res2)

    val fromWhile2 = mutableListOf<() -> Int>()
    var j0 = 1
    while (j0 <= 3) {
        val j1 = j0
        fromWhile2.add { j1 }
        j0++
    }
    val res3 = fromWhile2.map { it() }          // [1, 2, 3]
    println(res3)
}