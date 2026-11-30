package com.example.cli

open class A {
    /*final*/ fun foo() {}
    open fun bar() {}
}

open class B: A() {
    /*final*/ override fun bar() {
        super.bar()
    }
}

class C: B() {
    override fun bar() {
        super.bar()
    }
}