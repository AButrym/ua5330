package com.example.cli

fun main() {
    val name: String? = null
    println(name.toString())
    println(3.isOdd)
    val d = 3.14156
    println(d.entire)
    println(d.fraction)
    val html = html {
        append("some text")
    }
    println(html)
    var (a, b) = 1 to 2
    println("a = $a  b = $b")
    a = b.also { b = a }
    println("a = $a  b = $b")
}

fun html(init: StringBuilder.() -> Unit): String {
    val sb = StringBuilder()
    sb.append("<p>")
    sb.init()
    sb.append("</p>")
    return sb.toString()
}

val Int.isOdd: Boolean
    get() = this % 2 == 1

val Double.fraction: Int
    get() = this.toString().split(".")[1].toInt()

val Double.entire: Int
    get() = this.toString().split("\\.".toRegex())[0].toInt()

