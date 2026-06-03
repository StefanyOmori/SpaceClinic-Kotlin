package com.fiap.spaceclinic.data.datasource

import com.fiap.spaceclinic.model.Exam

val mockExams = listOf(
    Exam(
        id = 1,
        name = "Hemograma Completo",
        date = "15 Mar 2020",
        time = "10:30 AM",
        status = "Normal"
    ),
    Exam(
        id = 2,
        name = "Raio-X de Tórax",
        date = "15 Mar 2020",
        time = "10:30 AM",
        status = "Alteração"
    ),
    Exam(
        id = 3,
        name = "Eletrocardiograma",
        date = "15 Mar 2020",
        time = "10:30 AM",
        status = "Normal"
    ),
    Exam(
        id = 4,
        name = "Ultrassom Abdominal",
        date = "22 Mar 2020",
        time = "09:00 AM",
        status = "Normal"
    ),
    Exam(
        id = 5,
        name = "Tomografia Craniana",
        date = "28 Mar 2020",
        time = "14:15 PM",
        status = "Alteração"
    )
)