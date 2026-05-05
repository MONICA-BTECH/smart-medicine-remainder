package com.example.smarthealthassistant

import android.content.Context
import android.telephony.SmsManager
import android.widget.Toast

object SmsHelper {
    fun sendSms(context: Context, phoneNumber: String, message: String) {
        try {
            val smsManager: SmsManager = context.getSystemService(SmsManager::class.java)
            smsManager.sendTextMessage(phoneNumber, null, message, null, null)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
