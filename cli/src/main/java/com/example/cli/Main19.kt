package com.example.cli

open class Greeter {
    open val title: String = "Пан"
    init { println("Вітаю, $title") }             // title нащадка ще не встиг ініціалізуватись
}

class UkGreeter : Greeter() {
    override val title: String = "Пані"
}

fun main() {
    UkGreeter()      // Вітаю, null  (!)
}
