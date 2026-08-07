package com.yourname.semesterreg.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.yourname.semesterreg.model.StudentType
import com.yourname.semesterreg.ui.components.FloatingBottomNav
import com.yourname.semesterreg.ui.components.RegistrationCard
import com.yourname.semesterreg.ui.theme.DarkBackground
import com.yourname.semesterreg.ui.theme.DarkSurface
import com.yourname.semesterreg.ui.theme.TextLightGray
import com.yourname.semesterreg.viewmodel.RegistrationViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: RegistrationViewModel) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = DarkSurface,
                modifier = Modifier.width(300.dp)
            ) {
                Spacer(modifier = Modifier.height(48.dp))
                Box(
                    modifier = Modifier
                        .padding(horizontal = 24.dp)
                        .size(64.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("CST", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Student Portal", modifier = Modifier.padding(horizontal = 24.dp), style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(32.dp))
                HorizontalDivider(color = TextLightGray.copy(alpha = 0.2f))
                
                DrawerItem("Home") {
                    scope.launch { drawerState.close() }
                }
                DrawerItem("Registration History") {
                    scope.launch { drawerState.close() }
                    navController.navigate("history")
                }
                DrawerItem("Profile") {
                    scope.launch { drawerState.close() }
                    navController.navigate("profile")
                }
                DrawerItem("Settings") {
                    scope.launch { drawerState.close() }
                    navController.navigate("settings")
                }
                
                Spacer(modifier = Modifier.weight(1f))
                DrawerItem("Logout", isDestructive = true) {
                    scope.launch { drawerState.close() }
                    navController.navigate("login") { popUpTo("home") { inclusive = true } }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    ) {
        Scaffold(
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.1f), CircleShape)
                            .clickable { scope.launch { drawerState.open() } },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("☰", color = Color.White, style = MaterialTheme.typography.titleMedium)
                    }

                    Button(
                        onClick = { navController.navigate("history") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD166)),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.height(44.dp)
                    ) {
                        Text("View History", color = Color.Black, style = MaterialTheme.typography.labelLarge)
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.Gray, CircleShape)
                            .clip(CircleShape)
                    )
                }
            },
            bottomBar = {
                FloatingBottomNav(
                    onHomeClick = { /* Already here */ },
                    onSettingsClick = { navController.navigate("settings") }
                )
            },
            containerColor = DarkBackground
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Dashboard",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "Start Registration",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))
                
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(1000)),
                    modifier = Modifier.padding(horizontal = 24.dp)
                ) {
                    Column {
                        StudentType.entries.forEach { type ->
                            RegistrationCard(
                                title = type.label,
                                subtitle = "Semester Registration",
                                description = "Register for the current semester.",
                                cardColor = type.cardColor,
                                textColor = type.textColor,
                                onClick = {
                                    viewModel.setStudentType(type)
                                    navController.navigate("form")
                                }
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(120.dp)) // Space for floating bottom nav
            }
        }
    }
}

@Composable
fun DrawerItem(text: String, isDestructive: Boolean = false, onClick: () -> Unit) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        style = MaterialTheme.typography.titleMedium,
        color = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground
    )
}
