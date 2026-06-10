package com.example.e_commerceapp

import android.content.Context


class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE)

    fun saveLoginState(isLoggedIn: Boolean){
        prefs.edit()
            .putBoolean(
                "isLoggedIn",
                isLoggedIn
            )
            .apply()
    }

    fun isLoggedIn(): Boolean{

        return prefs.getBoolean(
            "isLoggedIn",
            false
        )
    }

}