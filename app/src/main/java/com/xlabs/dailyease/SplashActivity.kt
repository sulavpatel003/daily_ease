package com.xlabs.dailyease

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomOrange
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SplashScreen {
                // Navigate to MainDashboard after splash
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    // Fade animation state
    var visible by remember { mutableStateOf(false) }

    val alpha = animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 1000)
    )

    // Delay 2 seconds before moving to MainActivity
    LaunchedEffect(Unit) {
        visible = true
        delay(2000)
        onTimeout()
    }

    // Splash UI
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        CustomBackgroundColor.copy(alpha = 30f),
                        CustomOrange.copy(alpha = 2f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(alpha.value)  // apply fade
        ) {
            Image(
                painter = painterResource(id = R.drawable.daily), // Replace with your logo
                contentDescription = "App Logo",
//                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))

        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp) // optional padding from edges
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)  // distance from nav bar
                    .align(Alignment.BottomCenter),  // align at bottom
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "The secret of getting ahead",
                    fontSize = 20.sp,
                    color = CustomDarkBlueText,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "is getting started.",
                    fontSize = 20.sp,
                    color = CustomDarkBlueText,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "– Mark Twain",
                    fontSize = 12.sp,
                    color = CustomDarkBlueText,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}