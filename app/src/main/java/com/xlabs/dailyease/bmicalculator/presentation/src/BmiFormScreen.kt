package com.xlabs.dailyease.bmicalculator.presentation.src

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.xlabs.dailyease.bmicalculator.presentation.navigation.Routes
import com.xlabs.dailyease.bmicalculator.presentation.viewmodel.BmiViewModel
import com.xlabs.dailyease.bmicalculator.ui.components.GenderSelector
import com.xlabs.dailyease.bmicalculator.ui.components.UnitDropdown
import com.xlabs.dailyease.bmicalculator.utils.*
import com.xlabs.dailyease.contactapp.presentation.utils.CustomTextField
import com.xlabs.dailyease.ui.theme.*
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BmiFormScreen(
    navController: NavController,
    viewModel: BmiViewModel = viewModel()
) {

    val context = LocalContext.current

    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    // ✅ NEW (Feet & Inches)
    var feet by remember { mutableStateOf("") }
    var inches by remember { mutableStateOf("") }

    var weightUnit by remember { mutableStateOf("KG") }
    var heightUnit by remember { mutableStateOf("FT") }
    var gender by remember { mutableStateOf("Male") }

    var selectedDate by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = { BmiFormTopAppBar() },
        containerColor = CustomLightBackground
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            BMIInfoCard()
            Spacer(Modifier.height(16.dp))

            GenderSelector(gender) { gender = it }

            Spacer(Modifier.height(16.dp))

            // ===== WEIGHT =====
            Row(verticalAlignment = Alignment.CenterVertically) {

                CustomTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = "Weight",
                    leadingIcon = Icons.Default.LineWeight,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                UnitDropdown(
                    selected = weightUnit,
                    options = listOf("KG", "LBS")
                ) { weightUnit = it }
            }

            Spacer(Modifier.height(12.dp))

            // ===== HEIGHT =====
            Row(verticalAlignment = Alignment.CenterVertically) {

                if (heightUnit == "FT") {

                    CustomTextField(
                        value = feet,
                        onValueChange = { feet = it },
                        label = "Feet",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(Modifier.width(8.dp))

                    CustomTextField(
                        value = inches,
                        onValueChange = { inches = it },
                        label = "Inches",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )

                } else {

                    CustomTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = "Height",
                        leadingIcon = Icons.Default.Height,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(Modifier.width(8.dp))

                UnitDropdown(
                    selected = heightUnit,
                    options = listOf("FT", "INCH", "CM")
                ) { heightUnit = it }
            }

            Spacer(Modifier.height(12.dp))

            // ===== DATE PICKER =====
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = selectedDate ?: "",
                    onValueChange = {},
                    readOnly = true,

                    label = {
                        Text(
                            "Selected Date",
                            fontSize = 18.sp,
                            color = CustomDarkBlueText
                        )
                    },

                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),

                    // ✅ TEXT STYLE
                    textStyle = TextStyle(
                        color = Color.Black,
                        fontSize = 18.sp
                    ),
                    leadingIcon =  {
                        Icon(Icons.Default.DateRange, contentDescription = null)
                    },

                    // ✅ COLORS
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        cursorColor = Color.Black,

//                        // 🎨 BACKGROUND
//                        focusedContainerColor = CustomDarkBlueText,
//                        unfocusedContainerColor = CustomDarkBlueText,

                        // 🔲 BORDER
                        focusedBorderColor = CustomDarkBlueText,
                        unfocusedBorderColor = CustomDarkBlueText,

                        // 🏷 LABEL
                        focusedLabelColor = CustomDarkBlueText,
                        unfocusedLabelColor = CustomDarkBlueText
                    )
                )

                Spacer(Modifier.width(10.dp))

                Button(
                    shape = RoundedCornerShape(16.dp),
                    onClick = {
                        val calendar = Calendar.getInstance()
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                selectedDate = "%02d-%02d-%04d".format(dayOfMonth, month + 1, year)
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier
                        .height(45.dp),
//                        .weight(0.3f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CustomBackgroundColor,
                        contentColor = CustomDarkBlueText
                    ),
                ) {
                    Text("Date")
                }
            }

            Spacer(Modifier.height(40.dp))

            // ===== CALCULATE BUTTON =====
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CustomBackgroundColor,
                    contentColor = CustomDarkBlueText
                ),
                onClick = {

                    val weightValue = weight.toDoubleOrNull()

                    val heightMeters = when (heightUnit) {

                        "CM" -> {
                            val h = height.toDoubleOrNull()
                            if (h == null || h == 0.0) null else cmToMeters(h)
                        }

                        "INCH" -> {
                            val h = height.toDoubleOrNull()
                            if (h == null || h == 0.0) null else inchesToMeters(h)
                        }

                        "FT" -> {
                            val f = feet.toIntOrNull()
                            val i = inches.toIntOrNull()?.coerceIn(0, 11) ?: 0
                            if (f == null || f == 0) null else feetInchesToMeters(f, i)
                        }

                        else -> null
                    }

                    if (weightValue == null || heightMeters == null) {
                        Toast.makeText(context, "Enter valid data", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    val weightKg =
                        if (weightUnit == "KG") weightValue else lbsToKg(weightValue)

                    viewModel.saveBmi(
                        gender = gender,
                        weight = weightKg,
                        height = heightMeters,
                        measuredDate = selectedDate
                    )

                    navController.navigate(Routes.Result.route)
                }
            ) {
                Text("Calculate & Save BMI", fontSize = 18.sp, color = CustomDarkBlueText, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BmiFormTopAppBar() {
    TopAppBar(
        title = { Text("BMI Calculator", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = CustomDarkBlueText) },
        colors = TopAppBarDefaults.topAppBarColors(
//            containerColor = Color(0xFF1976D2) // Dark Blue
            containerColor = CustomBackgroundColor// Dark Blue
        ),
//        modifier = Modifier.shadow(elevation = 8.dp)
    )
}


@Composable
fun BMIInfoCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        colors = CardDefaults.cardColors(containerColor = CustomLightPink)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "BMI Formula, Categories & Unit Conversion",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = CustomDarkBlueText
            )

            Spacer(modifier = Modifier.height(12.dp))

            // BMI Formula
            Text(
                text = "BMI Formula",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "BMI = Weight (kg) / (Height (m) × Height (m))",
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            // BMI Categories
            Text(
                text = "BMI Categories",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = """
Underweight : < 18.5
Normal      : 18.5 – 24.9
Overweight  : 25 – 29.9
Obese       : ≥ 30
                """.trimIndent(),
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Unit Conversion
            Text(
                text = "Unit Conversion",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = """
Height:
• Inch → CM = inch × 2.54  
• CM → Meter = cm / 100  

Weight:
• KG → LBS = kg × 2.20462  
• LBS → KG = lbs / 2.20462
                """.trimIndent(),
                fontSize = 15.sp,
                color = Color.DarkGray
            )
        }
    }
}
