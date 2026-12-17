package com.isha.muzzchat.domain.model

data class Message(
    val id: Int, val text: String, val timestamp: Long, val isFromMe: Boolean
)
