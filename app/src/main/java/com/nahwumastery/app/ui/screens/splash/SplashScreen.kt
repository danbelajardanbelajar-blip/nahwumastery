package com.nahwumastery.app.ui.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nahwumastery.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val scale = remember { Animatable(0.5f) }
    val alpha = remember { Animatable(0f) }
    val taglineAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, animationSpec = tween(800, easing = EaseOutBack))
        alpha.animateTo(1f, animationSpec = tween(600))
        taglineAlpha.animateTo(1f, animationSpec = tween(600, delayMillis = 200))
        delay(1200)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(IslamicGreenDark, IslamicGreen, IslamicGreenLight)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
        ) {
            // Icon
            Text(
                text = "📖",
                fontSize = 72.sp
            )
            Spacer(Modifier.height(16.dp))
            // App name
            Text(
                text = "نَحْوُ",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = GoldAccent,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "NAHWU MASTERY",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                letterSpacing = 4.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Kuasai Nahwu dari Dasar hingga Mahir",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(taglineAlpha.value)
            )
            Spacer(Modifier.height(48.dp))
            // Decorative line
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.alpha(taglineAlpha.value)
            ) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(1.dp)
                        .background(GoldAccent.copy(alpha = 0.5f))
                )
                Text(
                    text = " ✦ بِسْمِ اللهِ ✦ ",
                    fontSize = 12.sp,
                    color = GoldAccent.copy(alpha = 0.8f)
                )
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(1.dp)
                        .background(GoldAccent.copy(alpha = 0.5f))
                )
            }
        }
    }
}
