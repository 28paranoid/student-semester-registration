package com.yourname.semesterreg.model

import androidx.compose.ui.graphics.Color

/**
 * The three student registration categories.
 * Each carries its card background and text color for the dark-themed UI.
 */
enum class StudentType(
    val label: String,
    val cardColor: Color,
    val textColor: Color
) {
    REGULAR("Regular Student", Color(0xFFD3F26A), Color(0xFF000000)),
    IN_SERVICE("In-Service Student", Color(0xFFFFD466), Color(0xFF000000)),
    SELF("Self Student", Color(0xFFF15D64), Color(0xFFFFFFFF))
}

/**
 * Complete registration form model covering personal details,
 * academic info, and optional repeat-module entries.
 */
data class RegistrationForm(
    // Personal Details
    val fullName: String = "",
    val dateOfBirth: String = "",
    val cidNumber: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val parentName: String = "",
    val parentPhone: String = "",
    // Academic Details
    val academicYear: String = "",
    val semester: String = "",
    // Type
    val studentType: StudentType = StudentType.REGULAR,
    // Modules to Repeat
    val modules: List<ModuleEntry> = emptyList()
)
