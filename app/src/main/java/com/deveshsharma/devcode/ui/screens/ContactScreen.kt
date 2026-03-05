package com.deveshsharma.devcode.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deveshsharma.devcode.R
@Composable
fun InputField(
    label: String,
    placeholder: @Composable (() -> Unit)? = null,
    value: String,
    onValueChange: (String) -> Unit,
    minLines : Int = 1
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            color = LocalContentColor.current,
            modifier = Modifier.padding(bottom = 4.dp),
            fontSize = 14.sp
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            placeholder = placeholder,
            minLines = minLines
        )
    }
}

@Composable
fun InfoCard(icon : ImageVector, title: String, subtitle: String){
    var contextColor = LocalContentColor.current
    var contextIconColor = if (contextColor.luminance() > 0.5f) colorResource(R.color.purple_500) else Color.Blue
    var contextBgIconColor = if (contextColor.luminance() > 0.5f) Color(0xFF9376D9).copy(alpha = 0.2f) else Color(
        0xFFCABEE5
    ).copy(alpha = 0.2f)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp).border(2.dp, LocalContentColor.current, RoundedCornerShape(12.dp))
        ,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(contextBgIconColor)
                    .padding(8.dp),
                tint = contextIconColor
            )
            Column(
                modifier = Modifier.padding(start = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            )
            {
                Text(text = title, fontWeight = FontWeight.ExtraLight)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = subtitle, fontWeight = FontWeight.Medium)

            }
        }

    }
}

@Composable
fun ContactScreen() {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    val scrollState = rememberScrollState()
    var contextColor = LocalContentColor.current
    var contextIconColor = if (contextColor.luminance() > 0.5f) colorResource(R.color.purple_500) else Color.Blue

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(scrollState)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Send,
                contentDescription = "Send",
                tint = contextIconColor,
                modifier = Modifier
                    .size(25.dp)
                    .rotate(-45f)
            )
            Text(
                text = "Contact Me",
                modifier = Modifier.padding(horizontal = 8.dp),
                color = LocalContentColor.current,
                fontSize = 30.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = "Let's work together on your next project",
            modifier = Modifier.padding(horizontal = 16.dp),
            color = LocalContentColor.current
        )
        Column(
            modifier = Modifier
                .padding(16.dp)
                .border(
                    0.1.dp, LocalContentColor.current,
                    RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Text(
                text = "Send Message",
                color = LocalContentColor.current,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp
            )
            Text(
                text = "Fill out the form below and I'll get back to you as soon as possible",
                color = LocalContentColor.current,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            InputField(
                label = "Name",
                value = name,
                placeholder = { Text(text = "Your Name") },
                onValueChange = { name = it },
            )

            InputField(
                label = "Email",
                placeholder = { Text(text = "your.email@example.com") },
                value = email,
                onValueChange = { email = it },
            )

            InputField(
                label = "Subject",
                placeholder = { Text("What's this about?")},
                value = subject,
                onValueChange = { subject = it },
            )

            InputField(
                label = "Tell me about project",
                placeholder = { Text(text = "Type your message here") },
                value = message,
                onValueChange = { message = it },
                minLines = 5
            )

            Button(
                onClick = { /* Handle send button click */ },
                modifier = Modifier
                    .fillMaxWidth().padding(top = 16.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = contextIconColor,
                    contentColor = Color.White
                )

            ) {
                Row(
                    modifier = Modifier.padding( 8.dp)
                ) {
                    Icon( imageVector = Icons.Default.Send, contentDescription = "Send", modifier = Modifier.size(20.dp).rotate(-45f))
                    Text(text = "Send Message", modifier = Modifier.padding(horizontal = 8.dp), fontSize = 16.sp)
                }

            }
        }
        Column(
            modifier = Modifier){
            InfoCard(Icons.Default.Mail, "Email", "your.email@example.com")
            InfoCard(Icons.Default.Phone, "Phone", "+91 9999999999")
            InfoCard(Icons.Default.LocationOn, "Location", "xyz street, Mumbai, India")
        }
    }
}
