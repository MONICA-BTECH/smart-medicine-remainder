package com.example.smarthealthassistant

object MedicineExtractor {

    fun extract(text: String): List<Medicine> {
        val medicines = mutableListOf<Medicine>()
        
        val lines = text.split("\n")
        
        // Extended noise words to include diagnostic headers
        val noiseWords = setOf(
            "DR", "DR.", "DATE", "AGE", "SEX", "NAME", "PRESCRIPTION", "HOSPITAL", "CLINIC", 
            "MG", "TAB", "CAP", "SYRUP", "ML", "TABLET", "CAPSULE", "RX",
            "DIAGNOSIS", "COMPLAINTS", "HISTORY", "EXAMINATION", "ADVICE", "INVESTIGATION"
        )

        for (line in lines) {
            val upperLine = line.uppercase().trim()
            if (upperLine.isEmpty() || upperLine.length < 3) continue

            val words = upperLine.split(Regex("\\s+"))
            
            val candidateWords = words.filter { 
                it.length > 2 && it.matches(Regex("^[A-Z0-9-]+$")) && !noiseWords.contains(it) 
            }

            if (candidateWords.isNotEmpty() && (upperLine.contains("MG") || upperLine.contains("TAB") || upperLine.contains("CAP"))) {
                medicines.add(
                    Medicine(
                        name = candidateWords.first() + if (candidateWords.size > 1 && candidateWords[1].matches(Regex(".*[0-9]+.*"))) " ${candidateWords[1]}" else "",
                        dosage = "1-0-1",
                        stock = 30,
                        dosesTakenToday = 0
                    )
                )
            } else if (upperLine.matches(Regex("^[A-Z]{4,}.*"))) {
                if (!noiseWords.contains(words[0])) {
                     medicines.add(
                        Medicine(
                            name = words[0],
                            dosage = "1-0-1",
                            stock = 30,
                            dosesTakenToday = 0
                        )
                    )
                }
            }
        }

        return medicines.distinctBy { it.name }
    }
}
