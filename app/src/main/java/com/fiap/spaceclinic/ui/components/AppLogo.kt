package com.fiap.spaceclinic.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun AppLogo() {
    Text(
        text = "SpaceClinic",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
}
