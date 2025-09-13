package com.saveetha.edualert

data class StaffGroup(
    val group_id: Int,
    val group_name: String,
    val group_code: String,
    val visibility: String,
    val created_at: String,
    val creator_id: Int // to track who created it
)
