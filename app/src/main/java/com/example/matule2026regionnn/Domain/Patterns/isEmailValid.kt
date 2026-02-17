package com.example.matule2026regionnn.Domain.Patterns

fun String.isEmailValid(): Boolean{
    return (!this.isEmpty()) && Regex("^[a-z0-9]+@[a-z0-9]+\\.[a-z]{2,}$").matches(this)
}

