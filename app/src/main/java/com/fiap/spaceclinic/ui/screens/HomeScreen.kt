package com.fiap.spaceclinic.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.spaceclinic.ui.components.SpaceClinicTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               onNotificationsClick: () -> Unit,
               onExamsClick: () -> Unit,
               onConsultationsClick: () -> Unit
) {

    var consultaConfirmada by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color(0xFF000A1E),
        topBar = {
            SpaceClinicTopBar(
                actions = {
                    IconButton(onClick = {
                        onNotificationsClick()
                    }) {
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notificações",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 18.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Olá, explorador! \uD83D\uDC4B",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Como podemos cuidar de você hoje?",
                fontSize = 18.sp,
                color = Color.White
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Ícone de calendário",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0xFF4FC3F7)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Próxima consulta",
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Dr. Luan Silva",
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Cardiologista",
                            fontSize = 15.sp
                        )
                        Text(
                            text = "20 Mai - 10:30 AM",
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                consultaConfirmada = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor =
                                    if (consultaConfirmada)
                                        Color(0xFF0D47A1)
                                    else
                                        Color(0xFF4FC3F7)
                            )
                        ) {
                            Text(
                                if (consultaConfirmada)
                                    "Confirmado"
                                else
                                    "Confirmar"
                            )
                        }
                    }
                }
            }
            Text(
                text = "Acesso rápido",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Row(
                modifier = Modifier.padding(vertical = 18.dp),
            ) {
                Button(
                    onClick = { onExamsClick() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4FC3F7))
                ) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = ""
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("Exames")
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { onConsultationsClick() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4FC3F7))
                ) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = ""
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("Consultas")
                }
            }
            Text(
                text = "Dicas de saúde",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Hidrate-se!",
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Beba pelo menos 2 litros de água.",
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Consulta",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0xFF4FC3F7)
                    )
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Atividade física",
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Caminhe 30 minutos diariamente.",
                            )
                    }
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Consulta",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0xFF4FC3F7)
                    )
                }
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Alimentação Saudável",
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Inclua frutas nas refeições.",
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Consulta",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0xFF4FC3F7)
                    )
                }
            }
        }
    }
}
