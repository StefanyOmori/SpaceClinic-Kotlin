package com.fiap.spaceclinic.data.datasource

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import com.fiap.spaceclinic.model.NotificationItem

val notifications = listOf(

    NotificationItem(
        title = "Consulta agendada",
        message = "Dr. Luna Silva - 10:30 AM",
        icon = Icons.Default.DateRange,
        read = false
    ),

    NotificationItem(
        title = "Resultado disponível",
        message = "Seu exame já pode ser visualizado.",
        icon = Icons.Default.List,
        read = true
    ),

    NotificationItem(
        title = "Nova mensagem",
        message = "Você recebeu uma mensagem médica.",
        icon = Icons.Default.Email,
        read = false
    ),

    NotificationItem(
        title = "Lembrete de medicamento",
        message = "Tomar Losartana às 20h.",
        icon = Icons.Default.Notifications,
        read = true
    )
)