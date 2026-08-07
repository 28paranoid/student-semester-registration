package com.yourname.semesterreg.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.yourname.semesterreg.ui.components.CustomButton
import com.yourname.semesterreg.ui.components.CustomDropdown
import com.yourname.semesterreg.ui.components.CustomTextField
import com.yourname.semesterreg.ui.components.ModuleCard
import com.yourname.semesterreg.viewmodel.RegistrationViewModel

@Composable
fun RegistrationFormScreen(navController: NavController, viewModel: RegistrationViewModel) {
    val form = viewModel.form
    val showErrors = viewModel.showErrors

    val bgColor = form.studentType.cardColor
    val contentColor = form.studentType.textColor

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = bgColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.navigateUp() },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.Black.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = contentColor)
                }
            }

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text(
                    text = "Semester Registration",
                    style = MaterialTheme.typography.headlineSmall,
                    color = contentColor,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = form.studentType.label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.8f)
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                SectionHeader("Personal Details", contentColor)
                
                CustomTextField(
                    label = "Full Name",
                    value = form.fullName,
                    onValueChange = viewModel::updateFullName,
                    isError = showErrors && form.fullName.isBlank(),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )
                
                CustomTextField(
                    label = "Date of Birth",
                    value = form.dateOfBirth,
                    onValueChange = viewModel::updateDateOfBirth,
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                CustomTextField(
                    label = "CID Number",
                    value = form.cidNumber,
                    onValueChange = viewModel::updateCidNumber,
                    isError = showErrors && form.cidNumber.isBlank(),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                CustomTextField(
                    label = "Phone Number",
                    value = form.phoneNumber,
                    onValueChange = viewModel::updatePhoneNumber,
                    isError = showErrors && form.phoneNumber.isBlank(),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                CustomTextField(
                    label = "Email Address",
                    value = form.email,
                    onValueChange = viewModel::updateEmail,
                    isError = showErrors && (form.email.isBlank() || !form.email.contains("@")),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                CustomTextField(
                    label = "Parent/Guardian Name",
                    value = form.parentName,
                    onValueChange = viewModel::updateParentName,
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                CustomTextField(
                    label = "Parent/Guardian Phone",
                    value = form.parentPhone,
                    onValueChange = viewModel::updateParentPhone,
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader("Academic Details", contentColor)
                
                CustomDropdown(
                    label = "Academic Year",
                    options = listOf("First Year", "Second Year", "Third Year", "Fourth Year"),
                    selectedValue = form.academicYear,
                    onValueChange = viewModel::updateAcademicYear,
                    isError = showErrors && form.academicYear.isBlank(),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )
                
                CustomDropdown(
                    label = "Semester",
                    options = listOf("Semester I", "Semester II"),
                    selectedValue = form.semester,
                    onValueChange = viewModel::updateSemester,
                    isError = showErrors && form.semester.isBlank(),
                    textColor = contentColor,
                    backgroundColor = Color.Black.copy(alpha = 0.05f)
                )

                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SectionHeader("Modules to Repeat", contentColor)
                    TextButton(onClick = viewModel::addModule) {
                        Text("+ Add Module", color = contentColor, fontWeight = FontWeight.Bold)
                    }
                }
                
                if (form.modules.isEmpty()) {
                    Text(
                        text = "No modules added.",
                        color = contentColor.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                } else {
                    form.modules.forEachIndexed { index, module ->
                        ModuleCard(
                            index = index,
                            module = module,
                            onUpdate = { updated -> viewModel.updateModule(index, updated) },
                            onRemove = { viewModel.removeModule(index) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
                
                CustomButton(
                    text = "Submit Registration",
                    onClick = {
                        if (viewModel.submitForm()) {
                            navController.navigate("confirmation")
                        }
                    },
                    color = Color.Black,
                    textColor = Color.White
                )
                
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, color: Color) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = color,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(color = color.copy(alpha = 0.2f), modifier = Modifier.padding(top = 8.dp))
    }
}
