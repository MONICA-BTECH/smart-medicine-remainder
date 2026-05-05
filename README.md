# Smart Health Assistant 🏥

Smart Health Assistant is a modern Android application designed to help users manage their medication schedules, track health vitals, and ensure they never miss a dose through intelligent reminders and emergency alerts.

## ✨ Features

### 🔍 Smart Prescription Scanning
*   **AI-Powered OCR**: Uses Google ML Kit to scan and extract medicine names directly from your prescription images.
*   **Automatic Setup**: Automatically adds scanned medicines to your daily schedule with default dosages and stock levels.

### 📅 Health Dashboard
*   **Vitals Tracking**: Keep track of your name, height, weight, Blood Pressure (BP), and Sugar levels.
*   **Weekly Progress**: Visual dashboard showing your medicine adherence over the last 7 days.
*   **Doctor Visit Reminder**: Automatically calculates and displays your next check-up date (scheduled every 3 months).

### 🔔 Intelligent Reminders
*   **Exact Alarms**: Precise 9:00 AM and 9:00 PM reminders that work even when the device is in idle/doze mode.
*   **Voice Alerts**: Audible reminders using Text-to-Speech to notify you when it's time for your medicine.
*   **Automatic SMS Alerts**: If a dose is missed for more than 30 minutes, the app automatically sends an SOS SMS to your emergency contact.

### 🎨 Modern UI/UX
*   **Material 3**: Built with the latest Jetpack Compose and Material 3 design standards.
*   **Vibrant Interface**: A clean, stylish UI using a professional Indigo and Emerald color palette.
*   **Stock Management**: Visual progress bars show remaining medicine stock, with "Low Stock" warnings.

## 🛠 Tech Stack

*   **Language**: [Kotlin](https://kotlinlang.org/)
*   **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
*   **Architecture**: MVVM / Repository Pattern
*   **AI/ML**: [ML Kit Text Recognition](https://developers.google.com/ml-kit/vision/text-recognition)
*   **Data Storage**: SharedPreferences with [Gson](https://github.com/google/gson)
*   **Background Tasks**: AlarmManager, Broadcast Receivers

## 📱 Permissions Required

To function correctly, the app requires the following permissions:
*   `CAMERA`: To scan prescriptions.
*   `SEND_SMS`: To notify emergency contacts about missed doses.
*   `SCHEDULE_EXACT_ALARM`: For precise medication reminders.
*   `POST_NOTIFICATIONS`: To show reminder alerts.
*   `RECEIVE_BOOT_COMPLETED`: To reschedule alarms after a device restart.

## 🚀 Getting Started

1.  **Clone the project**:
    ```bash
    git clone https://github.com/your-repo/smarthealthassistant.git
    ```
2.  **Open in Android Studio**:
    *   Import the project.
    *   Sync Gradle files.
3.  **Run the app**:
    *   Ensure you are using a device/emulator with API 31+ for full feature support (especially Exact Alarms).
    *   **Note**: Grant "Alarms & Reminders" permission in system settings when prompted.

---
*Stay healthy, stay smart!*
