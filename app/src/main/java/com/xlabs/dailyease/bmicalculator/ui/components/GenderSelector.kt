package com.xlabs.dailyease.bmicalculator.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomOrange
import com.xlabs.dailyease.ui.theme.CustomSoftPeach


@Composable
fun GenderSelector(selected: String, onSelect: (String) -> Unit) {
    val genders = listOf("Male", "Female", "Other")
    Box(
        modifier = Modifier.fillMaxWidth().height(50.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(color = CustomBackgroundColor)
    ) {
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {

            genders.forEach {
                TextButton(
                    onClick = { onSelect(it) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (it == selected) CustomOrange else CustomSoftPeach
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (it == selected){
                        Text(it, color = CustomDarkBlueText, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                    } else {
                        Text(it, color = CustomDarkBlueText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }

                }

//
            }
        }
    }
}