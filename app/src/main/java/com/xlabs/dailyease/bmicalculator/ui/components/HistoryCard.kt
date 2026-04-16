package com.xlabs.dailyease.bmicalculator.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.bmicalculator.data.local.BmiEntity
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomOrange

@Composable
fun HistoryCard(item: BmiEntity, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(14.dp),
//        colors = CardDefaults.cardColors(
//            containerColor = DarkGreen.copy(alpha = 0.5f, red = 0.5f)
//        )
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            CustomBackgroundColor.copy(alpha = 30f),
                            CustomOrange.copy(alpha = 2f)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(Modifier.padding(12.dp)) {
                Text(
                    "Created: ${item.createdDateTime}",
                    fontSize = 18.sp,
                    color = CustomDarkBlueText,
                    fontWeight = FontWeight.Bold
                )
                Text("Measured: ${item.measuredDate}", fontSize = 16.sp, color = CustomDarkBlueText)
                Text("Gender: ${item.gender}", fontSize = 16.sp, color = CustomDarkBlueText)
                Text("Weight: ${item.weight} kg", fontSize = 16.sp, color = CustomDarkBlueText)
                Text("Height: ${item.height} m", fontSize = 16.sp, color = CustomDarkBlueText)
                Text("BMI: ${"%.2f".format(item.bmi)}", fontSize = 16.sp, color = CustomDarkBlueText)
                Text(
                    item.category,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = CustomDarkBlueText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    shape = RoundedCornerShape(16.dp),
                    onClick = { onDelete() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = CustomDarkBlueText)
                ) {
                    Text("Delete", color = CustomBackgroundColor, fontSize = 18.sp)
                }
            }
        }
    }
}


