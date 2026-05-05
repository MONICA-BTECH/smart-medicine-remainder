package com.example.smarthealthassistant

data class Medicine(
    val name: String,
    val dosage: String,
    var stock: Int,
    var dosesTakenToday: Int = 0,
    val history: MutableMap<String, Int> = mutableMapOf() // Date string (yyyy-MM-dd) to doses taken
) {
    val isTakenToday: Boolean get() = dosesTakenToday > 0
    
    fun recordTake(date: String) {
        val current = history.getOrDefault(date, 0)
        history[date] = current + 1
        dosesTakenToday = history.getOrDefault(getTodayDate(), 0)
        stock--
    }
}

fun getTodayDate(): String {
    val sdf = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
    return sdf.format(java.util.Date())
}
