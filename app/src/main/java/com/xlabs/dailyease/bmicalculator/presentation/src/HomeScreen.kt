package com.xlabs.dailyease.bmicalculator.presentation.src


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.xlabs.dailyease.R
import com.xlabs.dailyease.bmicalculator.presentation.navigation.Routes
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomBrightGold
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomLightBackground
import com.xlabs.dailyease.ui.theme.CustomOrange
import com.xlabs.dailyease.ui.theme.CustomSoftPeach




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CustomLightBackground)
    ) {

        // TopAppBar
        TopAppBar(
            title = {
                Text(
                    "BMI Dashboard",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = CustomBackgroundColor,
                titleContentColor = CustomDarkBlueText,
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Middle Welcome Box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
//            contentAlignment = Alignment.Start
        ) {
            Text(
                text = "Welcome! Track your BMI here.",
                color = CustomDarkBlueText,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 14.dp)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Full-width Image
        Image(
            painter = painterResource(id = R.drawable.bmi_cg),
            contentDescription = "BMI Image",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2-column grid for buttons/cards
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                HomeButton(
                    title = "Calculate BMI",
                    color = CustomBrightGold
                ) { navController.navigate(Routes.BmiForm.route) }
            }
            item {
                HomeButton(
                    title = "View History",
                    color = CustomOrange
                ) { navController.navigate(Routes.History.route) }
            }
//            item {
//                HomeButton(
//                    title = "Profile",
//                    color = CustomSoftOrange
//                ) { navController.navigate(Routes.Profile.route) }
//            }
            item {
                HomeButton(
                    title = "Guideline",
                    color = CustomSoftPeach
                ) {
                    navController.navigate(Routes.GuideLine.route)
                }
            }
        }
    }
}

@Composable
fun HomeButton(title: String, color: Color, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .height(150.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = color),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                title,
                color = CustomDarkBlueText,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}