package com.fiap.spaceclinic.data.datasource

import com.fiap.spaceclinic.model.Consultation

val mockConsultations = listOf(
    Consultation(
        id = 1,
        doctorName = "Dr. Luan Silva",
        specialty = "Cardiologista",
        date = "20 Mai",
        time = "10:30 AM",
        status = "Agendada"
    ),
    Consultation(
        id = 2,
        doctorName = "Dr. Orion Martins",
        specialty = "Clínico Geral",
        date = "02 Mai",
        time = "09:00 AM",
        status = "Concluída"
    ),
    Consultation(
        id = 3,
        doctorName = "Dra. Estela Rocha",
        specialty = "Dermatologista",
        date = "15 Abr",
        time = "15:30 PM",
        status = "Concluída"
    ),
    Consultation(
        id = 4,
        doctorName = "Dr. André Busher",
        specialty = "Cardiologista",
        date = "10 Mai",
        time = "08:30 AM",
        status = "Concluída"
    ),
    Consultation(
        id = 5,
        doctorName = "Dra. Camila Ferreira",
        specialty = "Pediatra",
        date = "25 Mai",
        time = "14:00 PM",
        status = "Agendada"
    ),
    Consultation(
        id = 6,
        doctorName = "Dr. Rafael Costa",
        specialty = "Ortopedista",
        date = "18 Mai",
        time = "11:15 AM",
        status = "Concluída"
    )
)