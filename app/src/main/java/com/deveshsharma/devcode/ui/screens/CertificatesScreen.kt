package com.deveshsharma.devcode.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deveshsharma.devcode.R
import java.util.Date
import coil.compose.AsyncImage

@Composable
fun Certificate(title : String, platform : String, imageUrl : String, date : Date){
    var contextColor = LocalContentColor.current
    val contextIconColor = if (contextColor.luminance() > 0.5f) colorResource(R.color.purple_500) else Color.Blue
    val monthList = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December");
    val cardBgColor = if (contextColor.luminance() > 0.5f) Color(0xFF000000) else Color(0xFFFFFFFF)
    Column(
        modifier = Modifier.padding(10.dp).clip(shape = RoundedCornerShape(12.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier.fillMaxWidth().background(colorResource(R.color.purple_500))){
            AsyncImage(
                model = imageUrl, // The online image URL
                contentDescription = "Description of the image",
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
        }
        Column(modifier = Modifier.background(cardBgColor).fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                Text(text = title, fontWeight = FontWeight.Medium, fontSize = 25.sp, color = contextColor)
                Text(text = platform, fontSize = 15.sp, color = contextColor)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CalendarMonth, contentDescription = "Date", tint = contextIconColor
                    )
                    Text(text = "${monthList[date.month-1]} ${date.year}", fontSize = 15.sp, color = contextColor, modifier = Modifier.padding(start = 8.dp))

                }
            }


        }
    }
}
@Composable
fun CertificatesScreen() {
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
                imageVector = Icons.Outlined.Cake,
                contentDescription = "Certificates",
                tint = contextIconColor,
                modifier = Modifier
                    .size(25.dp)
            )
            Text(
                text = "Certificates",
                modifier = Modifier.padding(horizontal = 8.dp),
                color = contextColor,
                fontSize = 30.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = "Professional certifications and achievements",
            modifier = Modifier.padding(horizontal = 16.dp),
            color = contextColor
        )
        Column(
            modifier = Modifier
                .padding(16.dp)

        ) {
            Certificate("Python", "Great Learning", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQFqvMZ2vAmkvLIz3t9ZR4YbiHJlBDJQZKdZA&s" , Date(2023, 1, 1))
            Certificate("Java", "Udemy", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRoBuMvSuYezLE9rwI-zOJeIOmcIGfDPqOvFA&s" , Date(2023, 1, 1))
            Certificate("Kotlin", "Udemy", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRAeLo78kHEnOXRha7Q1uqL9-z0muu4zkwPAw&s" , Date(2023, 1, 1))
        }
    }
}
