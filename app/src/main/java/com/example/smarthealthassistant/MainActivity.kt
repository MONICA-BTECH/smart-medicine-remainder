package com.example.smarthealthassistant

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import com.example.smarthealthassistant.ui.theme.SmarthealthAssistantTheme

class MainActivity : ComponentActivity() {

    private val scanner = PrescriptionScanner()
    private val medicinesState = mutableStateListOf<Medicine>()

    private val imagePicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            scanner.scanFromUri(this@MainActivity, it) { text ->
                val meds = MedicineExtractor.extract(text)
                medicinesState.clear()
                medicinesState.addAll(meds)
                MedicineRepository.save(this@MainActivity, meds)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        AlarmHelper.setAlarms(this)

        setContent {
            SmarthealthAssistantTheme {
                var userStats by remember { mutableStateOf(UserStats()) }

                // ✅ Load data
                LaunchedEffect(Unit) {
                    val savedMeds = MedicineRepository.load(this@MainActivity)
                    medicinesState.clear()
                    medicinesState.addAll(savedMeds)
                    
                    userStats = UserRepository.load(this@MainActivity)
                }

                DashboardScreen(
                    userStats = userStats,
                    medicines = medicinesState,
                    onTaken = { targetMed ->
                        val index = medicinesState.indexOf(targetMed)
                        if (index != -1 && targetMed.stock > 0) {
                            val updatedMed = targetMed.copy(
                                stock = targetMed.stock - 1,
                                dosesTakenToday = targetMed.dosesTakenToday + 1
                            )
                            // Record in history map too
                            updatedMed.history[getTodayDate()] = updatedMed.dosesTakenToday
                            
                            medicinesState[index] = updatedMed
                            MedicineRepository.save(this@MainActivity, medicinesState)
                        }
                    },
                    onTakeAll = {
                        val today = getTodayDate()
                        val updatedList = medicinesState.map { med ->
                            if (med.stock > 0) {
                                val newDoses = med.dosesTakenToday + 1
                                val newMed = med.copy(
                                    stock = med.stock - 1,
                                    dosesTakenToday = newDoses
                                )
                                newMed.history[today] = newDoses
                                newMed
                            } else med
                        }
                        medicinesState.clear()
                        medicinesState.addAll(updatedList)
                        MedicineRepository.save(this@MainActivity, medicinesState)
                    },
                    onScanClick = {
                        imagePicker.launch("image/*")
                    }
                )
            }
        }
    }
}
