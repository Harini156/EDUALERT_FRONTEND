package com.saveetha.edualert

data class Announcement(
    val userName: String,           // Name of the person posting
    val date: String,               // Date of announcement
    val message: String,            // The announcement message
    val attachmentUrl: String? = null // Optional attachment (image/pdf/etc.)
)
