package com.saveetha.edualert

data class TaskGradesModel(
    val title: String,
    val description: String,
    val deadline: String,
    val grade: String,      // e.g., "A+", "85/100"
    val feedback: String    // e.g., "Good work, keep it up!"
)
