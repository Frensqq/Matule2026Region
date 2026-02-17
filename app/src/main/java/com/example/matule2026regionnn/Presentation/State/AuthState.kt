package com.example.matule2026regionnn.Presentation.State

import com.example.networklibrary.domain.model.ResponseAuth

data class AuthState(

    val email: String = "",
    val password: String = "",
    val passwordConfirm: String = password,

    val name: String = "",
    val patronymic: String = "",
    val surname: String = "",
    val date: String = "",
    val gender: String = "",

    val otpID: String = "",
    val OTPCode: String = "",

    val listGender: List<String> = listOf("Мужской", "Женнский", "Пол"),

    val Error: String? = null,
    val IsLoading : Boolean = false,
    val Success: Boolean = true,


)