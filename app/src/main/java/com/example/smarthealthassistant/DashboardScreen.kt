package com.example.smarthealthassistant

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Vibrant Colors
val PrimaryColor = Color(0xFF6366F1) // Vibrant Indigo
val SecondaryColor = Color(0xFF8B5CF6) // Purple
val AccentColor = Color(0xFF10B981) // Emerald
val DangerColor = Color(0xFFEF4444) // Rose
val BackgroundColor = Color(0xFFF8FAFC) // Light Slate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    userStats: UserStats,
    medicines: List<Medicine>,
    onTaken: (Medicine) -> Unit,
    onTakeAll: () -> Unit,
    onScanClick: () -> Unit
) {
    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "HEALTH AI", 
                        fontWeight = FontWeight.Black, 
                        letterSpacing = 2.sp,
                        color = PrimaryColor
                    ) 
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = PrimaryColor)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        floatingActionButton = {
            LargeFloatingActionButton(
                onClick = onScanClick,
                containerColor = PrimaryColor,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.QrCodeScanner, contentDescription = "Scan", modifier = Modifier.size(32.dp))
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Header Stats Card
            item {
                HealthStatsCard(userStats)
            }

            // Next Checkup Card
            item {
                DoctorVisitCard(userStats)
            }

            // Weekly Tracker Section
            item {
                WeeklyTracker(medicines)
            }

            // Medicine List Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Daily Schedule",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1E293B)
                    )
                    if (medicines.isNotEmpty()) {
                        TextButton(onClick = onTakeAll) {
                            Text("Take All", color = PrimaryColor, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            if (medicines.isEmpty()) {
                item { EmptyState() }
            } else {
                items(medicines) { med ->
                    VibrantMedicineCard(med, onTaken = { onTaken(med) })
                }
            }
            
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun HealthStatsCard(user: UserStats) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryColor)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.linearGradient(listOf(PrimaryColor, SecondaryColor))
                )
                .padding(24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Hello,", color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp)
                    Text(user.name, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                StatBubble("BP", user.bp, Icons.Default.Favorite)
                StatBubble("Sugar", user.sugar, Icons.Default.Bloodtype)
                StatBubble("Weight", user.weight, Icons.Default.Scale)
            }
        }
    }
}

@Composable
fun StatBubble(label: String, value: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(20.dp))
        Text(value, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
        Text(label, color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
    }
}

@Composable
fun DoctorVisitCard(user: UserStats) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(PrimaryColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Event, contentDescription = null, tint = PrimaryColor)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text("Next Doctor Visit", color = Color.Gray, fontSize = 14.sp)
                Text(user.getNextVisitDate(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1E293B))
            }
        }
    }
}

@Composable
fun WeeklyTracker(medicines: List<Medicine>) {
    Column {
        Text(
            "Weekly Progress",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E293B),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier.padding(20.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                days.forEachIndexed { index, day ->
                    DayProgress(day, index < 4) // Demo logic: Mon-Thu completed
                }
            }
        }
    }
}

@Composable
fun DayProgress(day: String, completed: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(day, fontSize = 12.sp, color = Color.Gray)
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(if (completed) AccentColor else DangerColor.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            if (completed) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            } else {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(DangerColor))
            }
        }
    }
}

@Composable
fun VibrantMedicineCard(med: Medicine, onTaken: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Background
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(PrimaryColor.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Medication, 
                    contentDescription = null, 
                    tint = PrimaryColor,
                    modifier = Modifier.size(32.dp)
                )
            }
            
            Spacer(Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = med.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1E293B)
                )
                Text(
                    text = "Dosage: ${med.dosage}",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                
                LinearProgressIndicator(
                    progress = { (med.stock / 30f).coerceIn(0f, 1f) },
                    modifier = Modifier.padding(vertical = 8.dp).fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = if (med.stock < 5) DangerColor else AccentColor,
                    trackColor = Color(0xFFF1F5F9)
                )
            }
            
            IconButton(
                onClick = onTaken,
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(if (med.isTakenToday) AccentColor else PrimaryColor)
            ) {
                Icon(
                    if (med.isTakenToday) Icons.Default.Check else Icons.Default.Add,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun EmptyState() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.CloudUpload, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
        Spacer(Modifier.height(16.dp))
        Text("No Data Found", fontWeight = FontWeight.Bold, color = Color.Gray)
        Text("Scan your prescription to start", color = Color.LightGray, fontSize = 14.sp)
    }
}
