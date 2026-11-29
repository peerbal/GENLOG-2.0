
package com.genlog.pro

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

private val DarkBackground = Color(0xFF080B12)
private val PanelColor = Color(0xFF151C29)
private val ElectricBlue = Color(0xFF2589FF)
private val Silver = Color(0xFFD5DCE8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = ElectricBlue,
                    background = DarkBackground,
                    surface = PanelColor
                )
            ) {
                GenlogApp()
            }
        }
    }
}

@Composable
fun GenlogApp() {
    var selectedTab by remember { mutableStateOf("Home") }

    Scaffold(
        containerColor = DarkBackground,
        bottomBar = {
            NavigationBar(
                containerColor = PanelColor
            ) {
                listOf(
                    "Home", "Jobs", "Tools", "Reports", "Profile"
                ).forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Text(
                                when (tab) {
                                    "Home" -> "⌂"
                                    "Jobs" -> "▣"
                                    "Tools" -> "⚙"
                                    "Reports" -> "▤"
                                    else -> "●"
                                },
                                fontSize = 20.sp
                            )
                        },
                        label = { Text(tab) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ElectricBlue,
                            selectedTextColor = ElectricBlue,
                            indicatorColor = ElectricBlue.copy(alpha = 0.15f)
                        )
                    )
                }
            }
        }
    ) { padding ->

        when (selectedTab) {
            "Home" -> HomeScreen(
                Modifier.padding(padding),
                onNavigate = { selectedTab = it }
            )

            "Jobs" -> ModuleScreen(
                "JOB MANAGEMENT",
                "Manage customers, work orders and technician assignments.",
                Modifier.padding(padding)
            )

            "Tools" -> ModuleScreen(
                "TECHNICIAN TOOLBOX",
                "Technical calculators, measurements and diagnostic tools.",
                Modifier.padding(padding)
            )

            "Reports" -> ModuleScreen(
                "REPORT CENTRE",
                "Prepare and manage professional service reports.",
                Modifier.padding(padding)
            )

            "Profile" -> ModuleScreen(
                "TECHNICIAN PROFILE",
                "Your GENLOG account and workspace.",
                Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigate: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "GENLOG 2.0",
                color = Silver,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "PROFESSIONAL TECHNICIAN PLATFORM",
                color = ElectricBlue,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )
        }

        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = PanelColor
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    Modifier.padding(20.dp)
                ) {
                    Text(
                        "GENLOG NEXUS AI",
                        color = ElectricBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "Your technical intelligence centre.",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "A central platform for diagnostics, " +
                        "technical knowledge and field operations.",
                        color = Silver
                    )

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = { onNavigate("Tools") },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("OPEN TECHNICIAN TOOLBOX")
                    }
                }
            }
        }

        item {
            Text(
                "WORKSPACE",
                color = Silver,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            ModuleCard(
                "JOB MANAGEMENT",
                "Customers, work orders and service history",
                "Jobs",
                onNavigate
            )
        }

        item {
            ModuleCard(
                "TECHNICAL TOOLBOX",
                "Calculators, measurements and diagnostics",
                "Tools",
                onNavigate
            )
        }

        item {
            ModuleCard(
                "REPORT GENERATOR",
                "Professional service documentation",
                "Reports",
                onNavigate
            )
        }

        item {
            ModuleCard(
                "TECHNICIAN PROFILE",
                "Your account and workspace",
                "Profile",
                onNavigate
            )
        }

        item {
            Text(
                "GENLOG PRO 2.0  •  FIELD SERVICE INTELLIGENCE",
                color = Color.Gray,
                fontSize = 10.sp,
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
    }
}

@Composable
fun ModuleCard(
    title: String,
    description: String,
    destination: String,
    onNavigate: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNavigate(destination) },
        colors = CardDefaults.cardColors(
            containerColor = PanelColor
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    description,
                    color = Silver,
                    fontSize = 12.sp
                )
            }

            Text(
                "›",
                color = ElectricBlue,
                fontSize = 30.sp
            )
        }
    }
}

@Composable
fun ModuleScreen(
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "GENLOG 2.0",
            color = ElectricBlue,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            title,
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            description,
            color = Silver,
            fontSize = 15.sp
        )

        Card(
            colors = CardDefaults.cardColors(
                containerColor = PanelColor
            )
        ) {
            Text(
                "Module foundation created. " +
                "Advanced functionality will be added in the next development stages.",
                color = Silver,
                modifier = Modifier.padding(18.dp)
            )
        }
    }
}
