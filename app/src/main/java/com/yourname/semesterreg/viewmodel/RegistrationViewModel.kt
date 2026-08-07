package com.yourname.semesterreg.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.yourname.semesterreg.model.ModuleEntry
import com.yourname.semesterreg.model.RegistrationForm
import com.yourname.semesterreg.model.StudentType

/**
 * Holds the in-progress + submitted registration form in memory.
 * No persistence (Room/backend) yet — swap this out later without
 * touching the UI screens.
 */
class RegistrationViewModel : ViewModel() {

    var form by mutableStateOf(RegistrationForm())
        private set

    // Validation state
    var showErrors by mutableStateOf(false)
        private set

    // Keep a simple in-memory list of everything "submitted" this session
    private val _submissions = mutableListOf<RegistrationForm>()
    val submissions: List<RegistrationForm> get() = _submissions

    fun setStudentType(type: StudentType) {
        form = form.copy(studentType = type)
    }

    // Update Personal Details
    fun updateFullName(value: String) { form = form.copy(fullName = value) }
    fun updateDateOfBirth(value: String) { form = form.copy(dateOfBirth = value) }
    fun updateCidNumber(value: String) { form = form.copy(cidNumber = value) }
    fun updatePhoneNumber(value: String) { form = form.copy(phoneNumber = value) }
    fun updateEmail(value: String) { form = form.copy(email = value) }
    fun updateParentName(value: String) { form = form.copy(parentName = value) }
    fun updateParentPhone(value: String) { form = form.copy(parentPhone = value) }

    // Update Academic Details
    fun updateAcademicYear(value: String) { form = form.copy(academicYear = value) }
    fun updateSemester(value: String) { form = form.copy(semester = value) }

    // Modules
    fun addModule() {
        val currentModules = form.modules.toMutableList()
        currentModules.add(ModuleEntry())
        form = form.copy(modules = currentModules)
    }

    fun updateModule(index: Int, module: ModuleEntry) {
        val currentModules = form.modules.toMutableList()
        if (index in currentModules.indices) {
            currentModules[index] = module
            form = form.copy(modules = currentModules)
        }
    }

    fun removeModule(index: Int) {
        val currentModules = form.modules.toMutableList()
        if (index in currentModules.indices) {
            currentModules.removeAt(index)
            form = form.copy(modules = currentModules)
        }
    }

    // Validation
    fun validateForm(): Boolean {
        showErrors = true
        if (form.fullName.isBlank()) return false
        if (form.cidNumber.isBlank()) return false
        if (form.phoneNumber.isBlank()) return false
        if (form.email.isBlank() || !form.email.contains("@")) return false
        if (form.academicYear.isBlank()) return false
        if (form.semester.isBlank()) return false
        
        // Validate modules if any are added
        for (module in form.modules) {
            if (module.moduleCode.isBlank() || module.moduleName.isBlank()) return false
        }
        
        return true
    }

    fun submitForm(): Boolean {
        if (validateForm()) {
            _submissions.add(form)
            showErrors = false
            return true
        }
        return false
    }

    fun resetForm() {
        val currentType = form.studentType
        form = RegistrationForm(studentType = currentType)
        showErrors = false
    }
}
