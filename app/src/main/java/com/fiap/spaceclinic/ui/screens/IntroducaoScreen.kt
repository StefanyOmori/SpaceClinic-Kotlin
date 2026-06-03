package com.fiap.spaceclinic.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.spaceclinic.R

@Composable
fun IntroducaoScreen(modifier: Modifier = Modifier, onNavigateToHome: () -> Unit, onBackClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
                modifier = modifier
                    .fillMaxSize()
                    .background(Color(0xFF000A1E))
                    .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "SpaceClinic",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Image(
            painter = painterResource(R.drawable.img_intro),
            contentDescription = "Logo da SpaceClinic",
        )
        Text(
            text = "Conectado com você, em qualquer lugar",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 18.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "O ClinicSpace leva atendimento médico de qualidade para regiões remotas via satélite",
            fontSize = 18.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { onBackClick() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF084BEF)
                ) ,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(18.dp),
            ) {
                Text("Voltar")
            }
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = { onNavigateToHome() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF084BEF)
                ) ,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(18.dp),
            ) {
                Text("Avançar")
            }
        }
    }
}
