package com.saveetha.edualert.models

data class AdminMessage(
    val id: String,
    val title: String,
    val content: String,
    val attachment: String?,
    val createdAt: String,
    val recipientType: String?,  // "students", "staff", or "both"
    val department: String?,
    val staffType: String?,
    val designation: String?,
    val year: String?,
    val stayType: String?,
    val gender: String?,
    val cgpa: String?,
    val backlogs: String?
)
