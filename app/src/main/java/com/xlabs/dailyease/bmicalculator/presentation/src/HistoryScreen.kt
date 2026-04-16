package com.xlabs.dailyease.bmicalculator.presentation.src


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.xlabs.dailyease.bmicalculator.presentation.viewmodel.BmiViewModel
import com.xlabs.dailyease.bmicalculator.ui.components.HistoryCard
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomLightBackground


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: BmiViewModel = viewModel()) {
    val history by viewModel.history.observeAsState(emptyList())

    // Full screen background with low opacity
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = CustomLightBackground)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { HistoryTopAppBar() }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(8.dp)
            ) {

//                Text(
//                    "BMI History",
//                    fontSize = 24.sp,
//                    fontWeight = FontWeight.Bold,
//                    modifier = Modifier.padding(8.dp)
//                )

                LazyColumn(
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(history) { item ->
                        HistoryCard(item) {
                            viewModel.deleteBmi(item)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryTopAppBar() {
    TopAppBar(
        title = {
            Text(
                text = "BMI History",
                color = CustomDarkBlueText,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = CustomBackgroundColor
        ),
//        modifier = Modifier.shadow(
//            elevation = 12.dp,
//            shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
//        )
    )
}


