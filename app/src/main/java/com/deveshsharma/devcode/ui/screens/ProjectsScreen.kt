package com.deveshsharma.devcode.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deveshsharma.devcode.R


@Composable
fun Project(title : String, desc : String, fork : Int, technos : List<String>){
    var contextColor = LocalContentColor.current
    val cardBgColor = if (contextColor.luminance() > 0.5f) Color(0xFF000000) else Color(0xFFFFFFFF)
    val chipBgColor = if (contextColor.luminance() > 0.5f) Color(0xFF2C2A2A) else Color(0xFFD3CCCC)
    Column(
        modifier = Modifier.padding(10.dp).clip(shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.fillMaxWidth().background(colorResource(R.color.purple_500)).height(180.dp))
            Column(modifier = Modifier.background(cardBgColor).fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(text = title, fontWeight = FontWeight.Medium, fontSize = 25.sp, color = contextColor)
                    Text(text = desc, fontSize = 15.sp, color = contextColor)
                    Row(
                        modifier = Modifier.padding(top=16.dp),
                    ) {
                        Icon(Icons.Outlined.Star, contentDescription = "Fork", tint = Color(
                            0xFFFFC107
                        )
                        )
                        Text(text="$fork", fontSize = 14.sp, modifier = Modifier.padding(start = 8.dp), color = contextColor)
                    }
                    Row(modifier = Modifier.padding(vertical = 16.dp)) {
                        technos.forEach {
                            Box(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .background(chipBgColor, RoundedCornerShape(8.dp)) // Correct: Apply shape to background
                            ) {
                                Text(
                                    text = it,
                                    fontSize = 14.sp,
                                    color = contextColor,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                        }

                    }
                }


        }
    }
}
@Composable
fun ProjectsScreen() {
    val contextColor = LocalContentColor.current
    val contextIconColor = if (contextColor.luminance() > 0.5f) colorResource(R.color.purple_500) else Color.Blue
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Folder,
                contentDescription = "Folder",
                tint = contextIconColor,
                modifier = Modifier
                    .size(25.dp)
            )
            Text(
                text = "Projects",
                modifier = Modifier.padding(horizontal = 8.dp),
                color = contextColor,
                fontSize = 30.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = "Featured work and open source contributions",
            modifier = Modifier.padding(horizontal = 16.dp),
            color = contextColor
        )
        Column(
            modifier = Modifier
                .padding(16.dp)

        ) {
            Project("DevCode", "Portfolio app made in Kotlin, Compose. It is made to practice ui in kotlin", 230, listOf("Kotlin", "Compose"))
            Project("SafarSaathi", "NextJS app with backend and frontend for hackathon. Full stack app.", 2304, listOf("NextJS", "MongoDb"))

            Project("iChat", "Real-time messaging app built with NextJS. It uses Socket.IO for real-time communication.", 3230, listOf("NextJS", "Socket.IO"))
        }
    }
}
