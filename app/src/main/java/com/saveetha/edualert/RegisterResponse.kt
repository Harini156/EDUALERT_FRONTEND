package com.saveetha.edualert

data class RegisterResponse(
    val status: String,
    val message: String,
    val user_id: String?,
    val session: SessionData?,
    val department: String? = null,
    val year: String? = null
)

data class SessionData(
    val user_id: String,
    val name: String,
    val email: String,
    val usertype: String
)

data class GenericResponse(
    val status: String,
    val message: String
)

data class MessageResponse(
    val success: Boolean? = null,
    val message: String? = null,
    val error: String? = null
)

data class ChangePasswordResponse(
    val status: String,
    val message: String
)

data class GetMessagesResponse(
    val status: String,
    val messages: List<SentMessage>
)

data class DeleteMessageResponse(
    val status: String,
    val message: String
)

data class HodMessageResponse(
    val status: Boolean,
    val message: String
)
data class StaffMessagesResponse(
    val status: String,
    val messages: List<Message>
)

data class StaffDetailsResponse(
    val status: String,
    val message: String,
    val data: StaffData?   // nested object
)

data class StaffData(
    val user_id: String,
    val dob: String?,
    val staff_type: String,
    val department: String?,
    val designation: String?,
    val phone: String?,
    val address: String?
)
