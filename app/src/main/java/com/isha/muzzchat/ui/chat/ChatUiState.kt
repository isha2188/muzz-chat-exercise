package com.isha.muzzchat.ui.chat

import com.isha.muzzchat.domain.model.ChatDisplayItem

data class ChatUiState(
    val displayItems: List<ChatDisplayItem> = emptyList(),
    val inputText: String = "",
    val contactName: String = "Sarah"
)
