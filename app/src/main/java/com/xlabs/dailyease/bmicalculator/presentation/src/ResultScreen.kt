package com.xlabs.dailyease.bmicalculator.presentation.src

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.xlabs.dailyease.bmicalculator.presentation.navigation.Routes
import com.xlabs.dailyease.bmicalculator.presentation.viewmodel.BmiViewModel
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomLightBackground
import com.xlabs.dailyease.ui.theme.CustomOrange



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    viewModel: BmiViewModel = viewModel(),
    navController: NavController
) {
    val history by viewModel.history.observeAsState(emptyList())
    val last = history.firstOrNull() ?: return

    // Full screen background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CustomLightBackground)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { BmiTopAppBar() }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                BmiResultCard(
                    bmi = String.format("%.2f", last.bmi),
                    status = last.category
                )

                Spacer(Modifier.height(55.dp))

                Button(
                    shape = RoundedCornerShape(16.dp),
                    onClick = { navController.navigate(Routes.History.route) },
                    modifier = Modifier.fillMaxWidth(0.8f).height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CustomBackgroundColor,   // Button background
                        contentColor = Color.White      // Text color
                    )
                ) {
                    Text("View History", fontSize = 18.sp, color = CustomDarkBlueText)
                }

                Spacer(Modifier.height(10.dp))

                Button(
                    shape = RoundedCornerShape(16.dp),
                    onClick = { navController.navigate(Routes.HomeRoute.route) },
                    modifier = Modifier.fillMaxWidth(0.8f).height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CustomBackgroundColor,   // Button background
                        contentColor = Color.White      // Text color
                    )
                ) {
                    Text("Go Home",fontSize = 18.sp, color = CustomDarkBlueText)
                }
            }
        }
    }
}

@Composable
fun BmiResultCard(
    bmi: String,
    status: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .shadow(
                elevation = 21.dp,
                shape = RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(CustomBackgroundColor.copy(alpha = 30f), CustomOrange.copy(alpha = 2f))
                    ),
                ).padding(24.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,

                ) {

                Text(
                    text = "Your BMI",
                    fontSize = 20.sp,
                    color = CustomDarkBlueText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = bmi,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    color = CustomDarkBlueText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = status,
                    fontSize = 24.sp,
                    color = CustomDarkBlueText,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BmiTopAppBar() {
    TopAppBar(
        title = {
            Text(
                text = "BMI Result",
                color = CustomDarkBlueText,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = CustomBackgroundColor
        ),
//        modifier = Modifier.shadow(
//            elevation = 12.dp,
//            shape = RoundedCornerShape(
//                bottomStart = 20.dp,
//                bottomEnd = 20.dp
//            )
//        )
    )
}