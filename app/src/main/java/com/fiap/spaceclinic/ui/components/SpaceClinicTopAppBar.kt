package com.fiap.spaceclinic.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpaceClinicTopBar(
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {}
) {
    val colors = TopAppBarDefaults.topAppBarColors(
        containerColor = Color(0xFF000A1E)
    )
    TopAppBar(
        modifier = modifier.background(Color(0xFF000A1E)),
        colors = colors,
        title = { AppLogo() },
        actions = actions
    )
}

@Preview
@Composable
private fun SpaceClinicTopBarPreview() {
    SpaceClinicTopBar()
}