package com.example.smarthealthassistant

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object MedicineRepository {

    private const val PREF = "med_data"
    private const val KEY = "list"

    fun save(context: Context, list: List<Medicine>) {
        val json = Gson().toJson(list)
        context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit().putString(KEY, json).apply()
    }

    fun load(context: Context): MutableList<Medicine> {
        val json = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY, null)

        return if (json != null) {
            val type = object : TypeToken<MutableList<Medicine>>() {}.type
            Gson().fromJson(json, type)
        } else mutableListOf()
    }
}