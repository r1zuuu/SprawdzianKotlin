package com.example.sprawdzian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CakeScreen()
            }
        }
    }
}

@Composable
fun CakeScreen() {
    val accent = Color(0xFFC7E36B)
    val bg = Color(0xFF11130B)
    val label = Color(0xFF9FA3A3)
    val value = Color(0xFFEDEDED)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(top = 16.dp)
    ) {
        Text(
            text = "Classic Vanilla Cake",
            color = accent,
            fontSize = 28.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.vanilla_cake),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 64.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            InfoItem(R.drawable.ic_time, "Prep", "15 min", accent, label, value)
            InfoItem(R.drawable.ic_cook, "Cook", "30 min", accent, label, value)
            InfoItem(R.drawable.ic_people, "Serves", "4", accent, label, value)
            InfoItem(R.drawable.ic_level, "Level", "Easy", accent, label, value)
        }
    }
}

@Composable
fun InfoItem(icon: Int, label: String, value: String, accent: Color, labelColor: Color, valueColor: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(28.dp),
            colorFilter = ColorFilter.tint(accent)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = label,
            color = labelColor,
            style = MaterialTheme.typography.labelMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = value,
            color = valueColor,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CakeScreenPreview() {
    MaterialTheme {
        CakeScreen()
    }
}