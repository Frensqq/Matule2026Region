package com.example.matule2026regionnn.Domain.Patterns

import com.google.gson.Gson
import java.text.SimpleDateFormat
import java.util.Locale

fun formatedDate(indate: String): String{
    val inFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
    val date = inFormat.parse(indate)

    val outFormat = SimpleDateFormat("dd MMMM, HH:mm", Locale("ru"))
    return outFormat.format(date)

}