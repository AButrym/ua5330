package com.example.cli

interface I1 {
    val prop: Int
        get() = 12
    companion object {
        operator fun invoke(i: Int): I1 {
            return object : I1 {
                override val prop: Int
                    get() = i
            }
        }
    }
}

fun main() {
    val o = I1(13)
    println(o.prop) // 13
}