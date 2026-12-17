package com.isha.muzzchat.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.usecase.ObserveChatTimelineUseCase
import com.isha.muzzchat.domain.usecase.SendMessageUseCase
import com.isha.muzzchat.domain.usecase.SimulateReplyUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel(
    private val observeTimeline: ObserveChatTimelineUseCase,
    private val sendMessage: SendMessageUseCase,
    private val simulateReply: SimulateReplyUseCase,
    private val seedConversation: suspend () -> Unit
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch { seedConversation() }
        viewModelScope.launch {
            observeTimeline().collect { items ->
                _uiState.update { it.copy(displayItems = items) }
            }
        }
    }

    fun onInputChange(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun onSend() {
        val draft = _uiState.value.inputText
        viewModelScope.launch {
            if (sendMessage(draft)) {
                _uiState.update { it.copy(inputText = "") }
                delay(REPLY_DELAY_MS)
                simulateReply(currentMessages())
            }
        }
    }

    private fun currentMessages(): List<Message> =
        _uiState.value.displayItems
            .filterIsInstance<ChatDisplayItem.MessageItem>()
            .map { it.message }

    companion object {
        const val REPLY_DELAY_MS = 1_500L

        fun factory(
            observeTimeline: ObserveChatTimelineUseCase,
            sendMessage: SendMessageUseCase,
            simulateReply: SimulateReplyUseCase,
            seedConversation: suspend () -> Unit
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                ChatViewModel(observeTimeline, sendMessage, simulateReply, seedConversation) as T
        }
    }
}
