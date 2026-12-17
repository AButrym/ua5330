package com.example.cli

fun main() {
    var notBlank: Validator = Validator { it.isNotBlank() }       // лямбда -> Validator
    val lambda1: (String) -> Boolean = { it.isNotBlank() }
    check1(notBlank, "abc")                              // ок
    check1(lambda1, "abc")                              // ок
    // notBlank = lambda1                               // not ok
    check1({ it.startsWith("A") }, "Anna")               // ок — лямбда прямо в аргументі
}

fun interface Validator {
    fun isValid(text: String): Boolean
}

fun check1(v: Validator, text: String) = if (v.isValid(text)) "ок" else "помилка"

interface Plain {
    fun isValid(text: String): Boolean
}

val plain1 = object : Plain {
    override fun isValid(text: String) = text.isNotEmpty()
}

//val plain2: Plain = { it.isNotEmpty() }