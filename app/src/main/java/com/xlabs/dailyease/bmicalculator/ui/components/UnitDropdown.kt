package com.xlabs.dailyease.bmicalculator.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText

@Composable
fun UnitDropdown(
    selected: String,
    options: List<String>,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }


    Box {
        OutlinedButton(onClick = { expanded = true },
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = CustomBackgroundColor,
                contentColor = CustomDarkBlueText
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(selected, fontSize = 14.sp)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },

            ) {
            options.forEach { unit ->
                DropdownMenuItem(
                    text = { Text(unit, color = CustomDarkBlueText) },
                    onClick = {
                        onSelected(unit)
                        expanded = false
                    },
                    modifier = Modifier.background(
                        if (unit == selected) CustomBackgroundColor else Color.White
                    )
                )
            }
        }
    }
}