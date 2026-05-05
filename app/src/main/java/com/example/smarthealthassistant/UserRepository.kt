package com.example.smarthealthassistant

import android.content.Context
import com.google.gson.Gson

object UserRepository {
    private const val PREF = "user_data"
    private const val KEY = "stats"

    fun save(context: Context, stats: UserStats) {
        val json = Gson().toJson(stats)
        context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit().putString(KEY, json).apply()
    }

    fun load(context: Context): UserStats {
        val json = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY, null)
        return if (json != null) {
            try {
                Gson().fromJson(json, UserStats::class.java)
            } catch (e: Exception) {
                defaultStats()
            }
        } else {
            defaultStats()
        }
    }

    private fun defaultStats() = UserStats(
        name = "Ganesan",
        height = "175 cm",
        weight = "70 kg",
        bp = "120/80",
        sugar = "90 mg/dL",
        phone = "9940859327" // Default emergency contact
    )
}
