package com.xlabs.dailyease.bmicalculator.presentation.src

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.xlabs.dailyease.R
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomLightBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuidelineScreen(navController: NavHostController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BMI Health Guidelines", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)

                        Image(
                            painter = painterResource(id = R.drawable.arrow_back),
                            contentDescription = "Arrow Image",
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CustomLightBackground)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            GuidelineCard(
                "Unit Conversion",
                """
Height:
• Inch → CM = inch × 2.54
• CM → Meter = cm / 100

Weight:
• KG → LBS = kg × 2.20462
• LBS → KG = lbs / 2.20462
                """.trimIndent()
            )

            GuidelineCard(
                "BMI Formula",
                """
BMI = Weight (kg) / (Height (m) × Height (m))

Example:
Weight = 70kg
Height = 1.75m
BMI = 70 / (1.75 × 1.75) = 22.86
                """.trimIndent()
            )

            GuidelineCard(
                "BMI Categories",
                """
Underweight : < 18.5  
Normal      : 18.5 – 24.9  
Overweight  : 25 – 29.9  
Obese       : ≥ 30
                """.trimIndent()
            )

            GuidelineCard(
                "Underweight",
                """
Cause:
• Poor nutrition
• Skipping meals
• Illness or high metabolism
• Stress or depression

Symptoms:
• Weakness
• Fatigue
• Hair fall
• Dizziness

Diseases:
• Anemia
• Vitamin deficiency
• Weak immunity
• Osteoporosis

Prevention:
• Eat 5–6 meals daily
• Milk, eggs, nuts, fruits
• Protein-rich diet
• Strength exercise
• Doctor consultation
                """.trimIndent()
            )

            GuidelineCard(
                "Normal Weight",
                """
Benefits:
• Healthy body
• Strong immunity
• Low disease risk

Prevention:
• Balanced diet
• Daily walking/exercise
• Enough sleep
• Drink water
• Avoid junk food
                """.trimIndent()
            )

            GuidelineCard(
                "Overweight",
                """
Cause:
• Junk food
• No exercise
• High calorie intake
• Sitting lifestyle

Symptoms:
• Breathlessness
• Joint pain
• Tiredness
• Belly fat

Diseases:
• High BP
• Diabetes
• Heart problems
• Fatty liver

Prevention:
• Reduce sugar & fried food
• Walk 30–45 minutes daily
• Portion control
• More fruits & vegetables
                """.trimIndent()
            )

            GuidelineCard(
                "Obese",
                """
Cause:
• Long-term unhealthy eating
• No physical activity
• Genetics
• Hormonal problems

Symptoms:
• Heavy breathing
• Chest pain
• Depression
• Low energy

Diseases:
• Heart attack
• Stroke
• Diabetes
• Kidney issues
• Cancer risk

Prevention:
• Medical consultation
• Diet plan
• Daily workout
• Sugar & carbs reduction
• Weight monitoring
                """.trimIndent()
            )

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
fun GuidelineCard(title: String, content: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = CustomDarkBlueText
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                content,
                fontSize = 17.sp,
                color = CustomDarkBlueText
            )
        }
    }
}