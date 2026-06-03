package com.fiap.spaceclinic.data.datasource

import com.fiap.spaceclinic.model.ExamInfo

val exams = listOf(
    ExamInfo(
        name = "Hemograma Completo",
        description = "Avalia células do sangue. Realizado por meio de coleta de sangue."
    ),
    ExamInfo(
        name = "Raio-X de Tórax",
        description = "Analisa pulmões e estruturas torácicas. Feito com emissão controlada de raios X."
    ),
    ExamInfo(
        name = "Eletrocardiograma",
        description = "Avalia a atividade elétrica do coração através de eletrodos na pele."
    ),
    ExamInfo(
        name = "Ultrassom Abdominal",
        description = "Examina órgãos internos usando ondas sonoras de alta frequência."
    ),
    ExamInfo(
        name = "Tomografia Computadorizada",
        description = "Produz imagens detalhadas do corpo através de raios X e processamento digital."
    )
)
