package com.fiap.spaceclinic.model

data class Consultation(
    val id: Int,
    val doctorName: String,
    val specialty: String,
    val date: String,
    val time: String,
    val status: String
)