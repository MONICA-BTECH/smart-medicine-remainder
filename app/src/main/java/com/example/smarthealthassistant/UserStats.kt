package com.example.smarthealthassistant

data class UserStats(
    var name: String = "User",
    var height: String = "--",
    var weight: String = "--",
    var bp: String = "--",
    var sugar: String = "--",
    var phone: String = "",
    var lastDoctorVisit: Long = System.currentTimeMillis() // Timestamp
) {
    fun getNextVisitDate(): String {
        val calendar = java.util.Calendar.getInstance()
        calendar.timeInMillis = lastDoctorVisit
        calendar.add(java.util.Calendar.MONTH, 3)
        val sdf = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
        return sdf.format(calendar.time)
    }
}
