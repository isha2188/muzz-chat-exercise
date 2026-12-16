package com.isha.muzzchat.domain

data class Message(
    val id: Int, val text: String, val timestamp: Long, val isFromMe: Boolean
)
