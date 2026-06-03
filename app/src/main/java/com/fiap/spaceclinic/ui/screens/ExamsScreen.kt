package com.fiap.spaceclinic.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fiap.spaceclinic.data.datasource.exams
import com.fiap.spaceclinic.data.datasource.mockExams
import com.fiap.spaceclinic.ui.components.ExamCard
import com.fiap.spaceclinic.ui.components.ExamInfoCard
import com.fiap.spaceclinic.ui.components.HeaderSection
import com.fiap.spaceclinic.ui.theme.SpaceClinicTheme

@Composable
fun ExamsScreen(modifier: Modifier = Modifier, onBackClick: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF000A1E))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onBackClick() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            HeaderSection(title = "Exames")

        }

        Spacer(modifier = Modifier.height(18.dp))

        Row {
            Spacer(modifier = Modifier.width(15.dp))
            HeaderSection(title = "Meus exames")
        }

        Spacer(modifier = Modifier.height(18.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(mockExams) { exam ->
                ExamCard(
                    exam = exam
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row {
            Spacer(modifier = Modifier.width(15.dp))
            HeaderSection(title = "Saiba mais sobre os tipos de exames")
        }

        Spacer(modifier = Modifier.height(18.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(exams) { exam ->
                ExamInfoCard(exam)
            }
        }

    }
}

