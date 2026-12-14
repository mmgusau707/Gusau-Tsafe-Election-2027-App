package com.example.gusaustafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ElectionApp()
        }
    }
}

@Composable
fun ElectionApp() {
    var selected by remember { mutableStateOf("Dashboard") }

    val green = Color(0xFF087443)

    MaterialTheme {
        Scaffold(
            topBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(green)
                        .padding(18.dp)
                ) {
                    Text(
                        "GUSAU–TSAFE",
                        color = Color.White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "ELECTION COMMAND CENTER 2027",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color(0xFFF3F5F4))
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("Dashboard", "Situation", "Reporting").forEach {
                        Text(
                            it,
                            modifier = Modifier
                                .clickable { selected = it }
                                .padding(12.dp),
                            color = green,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.padding(16.dp)
                ) {
                    item {
                        when (selected) {
                            "Dashboard" -> {
                                Text(
                                    "Election Dashboard",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(16.dp))

                                DashboardCard("Total LGAs", "2")
                                DashboardCard("Total Wards", "Loading...")
                                DashboardCard("Polling Units", "Loading...")
                                DashboardCard("Registered Agents", "0")
                                DashboardCard("Reports Received", "0")
                            }

                            "Situation" -> {
                                Text(
                                    "Election Situation Room",
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                DashboardCard("Election Incidents", "0")
                                DashboardCard("Pending Reports", "0")
                                DashboardCard("Verified Reports", "0")
                            }

                            "Reporting" -> {
                                Text(
                                    "Polling Unit Reporting",
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text("Agent Information")
                                var agent by remember { mutableStateOf("") }
                                var phone by remember { mutableStateOf("") }
                                var pollingUnit by remember { mutableStateOf("") }

                                OutlinedTextField(
                                    value = agent,
                                    onValueChange = { agent = it },
                                    label = { Text("Agent Name") }
                                )

                                OutlinedTextField(
                                    value = phone,
                                    onValueChange = { phone = it },
                                    label = { Text("Phone Number") }
                                )

                                OutlinedTextField(
                                    value = pollingUnit,
                                    onValueChange = { pollingUnit = it },
                                    label = { Text("Polling Unit") }
                                )

                                Button(
                                    onClick = {},
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Submit Report")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(title, color = Color.Gray)
            Text(
                value,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF087443)
            )
        }
    }
}
