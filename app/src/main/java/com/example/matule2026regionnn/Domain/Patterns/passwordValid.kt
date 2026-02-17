package com.example.matule2026regionnn.Domain.Patterns

fun validateStringRegex(input: String): Boolean {
    return input.any { it.isUpperCase() } &&
            input.any { it.isLowerCase() } &&
            input.any { it.isDigit() } &&
            input.any { !it.isLetterOrDigit() }
}