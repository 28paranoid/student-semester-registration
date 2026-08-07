package com.yourname.semesterreg.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yourname.semesterreg.model.ModuleEntry
import com.yourname.semesterreg.ui.theme.DarkCard

@Composable
fun ModuleCard(
    index: Int,
    module: ModuleEntry,
    onUpdate: (ModuleEntry) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Module ${index + 1}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = onRemove) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove module",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            CustomTextField(
                label = "Module Code",
                value = module.moduleCode,
                onValueChange = { onUpdate(module.copy(moduleCode = it)) },
                isError = module.moduleCode.isBlank(),
                errorMessage = "Required"
            )

            CustomTextField(
                label = "Module Name",
                value = module.moduleName,
                onValueChange = { onUpdate(module.copy(moduleName = it)) },
                isError = module.moduleName.isBlank(),
                errorMessage = "Required"
            )

            CustomTextField(
                label = "Credit Hours",
                value = module.creditHours,
                onValueChange = { onUpdate(module.copy(creditHours = it)) }
            )
        }
    }
}
