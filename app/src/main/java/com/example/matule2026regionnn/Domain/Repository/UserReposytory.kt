package com.example.matule2026regionnn.Domain.Repository

import android.content.Context
import android.content.SharedPreferences

object UserReposytory {

    private lateinit var actSystem: SharedPreferences

    fun init(context: Context){
        actSystem = context.getSharedPreferences("actSystem", Context.MODE_PRIVATE)
    }

    var Test: String
        get() = actSystem.getString("Test", "")!!
        set(value) = actSystem.edit().putString("Test", value).apply()

    var UserId: String
        get() = actSystem.getString("UserId","")!!
        set(value) = actSystem.edit().putString("UserId",value).apply()

    var Token: String
        get() = actSystem.getString("Token","")!!
        set(value) = actSystem.edit().putString("Token",value).apply()

    var Email: String
        get() = actSystem.getString("Email","")!!
        set(value) = actSystem.edit().putString("Email",value).apply()

    var Name: String
        get() = actSystem.getString("Name","")!!
        set(value) = actSystem.edit().putString("Name",value).apply()
    var Notification: Boolean
        get() = actSystem.getBoolean("Notification",false)!!
        set(value) = actSystem.edit().putBoolean("Notification",value).apply()

    var act:Int
        get() = actSystem.getInt("act", 0)
        set(value) = actSystem.edit().putInt("act",value).apply()


    var pin: String
        get() = actSystem.getString("pin","")!!
        set(value) = actSystem.edit().putString("pin", value).apply()






















}