package com.xlabs.dailyease.homescreen

import com.xlabs.dailyease.R
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.BmiActivity
import com.xlabs.dailyease.contactapp.ContactActivity
import com.xlabs.dailyease.dictionary.DictionaryActivity
import com.xlabs.dailyease.notes.NoteActivity
import com.xlabs.dailyease.ui.theme.CustomAmberLight
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomBrightGold
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomOrange
import com.xlabs.dailyease.ui.theme.CustomPeach
import com.xlabs.dailyease.ui.theme.CustomSoftPeach
import com.xlabs.dailyease.weather.Weather

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboard(activity: ComponentActivity) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "DailyEase Dashboard",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText
                )
            )
        }
    ) { padding ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(color = CustomAmberLight.copy(alpha = 0.5f))

        ) {

            //  PNG Image here
            Image(
                painter = painterResource(id = R.drawable.daily), // replace name
                contentDescription = "Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
//                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            //  Your Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(getDashboardItems(activity)) { item ->
                    DashboardCard(
                        title = item.title,
                        color = item.color,
                        onClick = item.onClick
                    )
                }
            }
        }

    }
}


data class DashboardItem(
    val title: String,
    val color: Color,
    val onClick: () -> Unit
)

fun getDashboardItems(activity: ComponentActivity): List<DashboardItem> {
    return listOf(

        DashboardItem("Weather", CustomOrange) {
            activity.startActivity(Intent(activity, Weather::class.java))
        },

        DashboardItem("BMI", CustomBrightGold) {
            activity.startActivity(Intent(activity, BmiActivity::class.java))
        },

        DashboardItem("Contacts", CustomPeach) {
            activity.startActivity(Intent(activity, ContactActivity::class.java))
        },

        DashboardItem("Dictionary", CustomSoftPeach) {
            activity.startActivity(Intent(activity, DictionaryActivity::class.java))
        },


        DashboardItem("Note", CustomBackgroundColor) {
            activity.startActivity(Intent(activity, NoteActivity::class.java))
        },


    )
}







