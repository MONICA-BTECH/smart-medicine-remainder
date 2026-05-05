package com.example.smarthealthassistant

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        // 🔔 Notification
        NotificationHelper.show(
            context,
            "Medicine Reminder",
            "Time to take your medicine"
        )

        // 🔊 Voice Alert
        VoiceHelper.speak(
            context,
            "Attention: Please take your medicine now. It is important for your health."
        )

        // ⏳ Missed Dose Check after 30 mins (for demo use 30 sec)
        Handler(Looper.getMainLooper()).postDelayed({
            val medicines = MedicineRepository.load(context)
            val user = UserRepository.load(context)

            val notTaken = medicines.any { !it.isTakenToday }

            if (notTaken) {
                // Second notification for the user
                NotificationHelper.show(
                    context,
                    "Urgent: Missed Dose",
                    "You still haven't taken your medicine. Please do so immediately."
                )
                
                // 🔊 Second Voice Alert
                VoiceHelper.speak(
                    context,
                    "Warning: You have missed your scheduled dose. Please take your medicine immediately."
                )

                // 📱 SMS Alert to Emergency Contact
                if (user.phone.isNotEmpty()) {
                    val message = "Urgent Alert from Smart Health Assistant: ${user.name} has missed their scheduled medicine dose at 9:00 PM. Please check on them."
                    SmsHelper.sendSms(context, user.phone, message)
                }
            }
        }, 30000) // 30 seconds for testing
    }
}
