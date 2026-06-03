package com.fiap.spaceclinic.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun HeaderSection(title:String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
}

@Preview
@Composable
private fun HeaderSectionPreview() {
    HeaderSection(title = "Notificações")
}