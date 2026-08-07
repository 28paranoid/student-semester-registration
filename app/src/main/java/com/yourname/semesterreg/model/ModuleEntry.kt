package com.yourname.semesterreg.model

/**
 * Represents a single module that a student wants to repeat.
 * Added/removed dynamically on the registration form.
 */
data class ModuleEntry(
    val moduleCode: String = "",
    val moduleName: String = "",
    val creditHours: String = ""
)
