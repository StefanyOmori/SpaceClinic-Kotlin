package com.fiap.spaceclinic.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.spaceclinic.R
import com.fiap.spaceclinic.ui.components.LogoAnimated
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToIntroducao: () -> Unit
) {

    LaunchedEffect(Unit) {
        delay(6000)
        onNavigateToIntroducao()
    }

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "Logo da SpaceClinic",
                )
                Text(
                    text = "SpaceClinic",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    )
                Spacer(modifier = Modifier.height(20.dp))
                LogoAnimated()
            }
        }
    }

}
