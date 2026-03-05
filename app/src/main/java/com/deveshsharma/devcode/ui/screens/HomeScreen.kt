package com.deveshsharma.devcode.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deveshsharma.devcode.R
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue




@Composable
fun LoopingTypingText(
    phrases: List<String>,
    color: Color
) {
    var phraseIndex by remember { mutableStateOf(0) }
    var textToDisplay by remember { mutableStateOf("") }

    LaunchedEffect(phraseIndex) {
        val currentPhrase = phrases[phraseIndex]

        // Type forward
        currentPhrase.forEachIndexed { index, _ ->
            textToDisplay = currentPhrase.substring(0, index + 1)
            delay(100)
        }

        delay(2000) // Wait at the end

        // Type backward (Delete)
        for (i in currentPhrase.length downTo 0) {
            textToDisplay = currentPhrase.substring(0, i)
            delay(50)
        }

        // Move to next phrase
        phraseIndex = (phraseIndex + 1) % phrases.size
    }

    Text(
        text = textToDisplay,
        color = color,
        fontSize = 20.sp,
        fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
    )
}

@Composable
fun HomeScreen() {
    val contentColor = LocalContentColor.current
    val contrastContentColor = if (contentColor.luminance() > 0.5f) colorResource(R.color.gradient_start) else Color.White
    val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .border(
                    width = 2.dp,
                    color = contentColor,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile_pic),
                contentDescription = "Profile Pic",
                // 1. fillMaxSize makes it fill the 150dp Box
                // 2. clip(CircleShape) makes the image round
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                // 3. ContentScale.Crop ensures the image fills the circle without gaps
                contentScale = ContentScale.Crop
            )
        }

        Text( text = "Devesh Sharma",
            modifier = Modifier.padding(10.dp),
            color = contentColor,
            fontSize = 25.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        LoopingTypingText(
            phrases = listOf("Android Developer", "Kotlin Enthusiast", "UI/UX Designer"),
            color = contentColor
        )


        Text(
            text = "Passionate about creating beautiful and functional applications. Specialized in Kotlin, Java, Python, NextJS, MongoDb, Node.js, and mobile development.",
            modifier = Modifier.padding(20.dp, 5.dp),
            color = contentColor,
            fontSize = 15.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        Row( modifier = Modifier, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            FloatingActionButton( onClick = {
                uriHandler.openUri("https://www.linkedin.com/in/yourprofile")
            }, modifier = Modifier.clip(CircleShape).border(2.dp, contentColor, CircleShape), containerColor = contrastContentColor) {
                Icon(Icons.Default.Public, contentDescription = "Github")
            }
            FloatingActionButton( onClick = {
                uriHandler.openUri("https://www.linkedin.com/in/yourprofile")
            },  modifier = Modifier.clip(CircleShape).border(2.dp, contentColor, CircleShape), containerColor = contrastContentColor ) {
                Icon(Icons.Default.Build, contentDescription = "LinkedIn")

            }
            FloatingActionButton( onClick = {
                uriHandler.openUri("https://www.linkedin.com/in/yourprofile")
            },  modifier = Modifier.clip(CircleShape).border(2.dp, contentColor, CircleShape), containerColor = contrastContentColor) {
                Icon(Icons.Default.Mail, contentDescription = "LinkedIn")

            }
        }

        Button( onClick = {
            uriHandler.openUri("https://www.linkedin.com/in/yourprofile")
        }, modifier = Modifier.padding(30.dp).fillMaxWidth(0.8f)) {
            Text(
                text = "View My Work",
                modifier = Modifier.padding(5.dp),
                color = contrastContentColor
            )
        }
    }
}
