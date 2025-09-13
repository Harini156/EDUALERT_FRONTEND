package com.saveetha.edualert

data class StudentGrp(
    val id: String,
    val name: String,
    val type: String,   // "my", "public", "private"
    val description: String = ""
)
