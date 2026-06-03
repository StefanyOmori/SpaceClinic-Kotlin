package com.fiap.spaceclinic.model

import androidx.compose.ui.graphics.vector.ImageVector

data class NotificationItem(
    val title: String,
    val message: String,
    val icon: ImageVector,
    val read: Boolean
)

