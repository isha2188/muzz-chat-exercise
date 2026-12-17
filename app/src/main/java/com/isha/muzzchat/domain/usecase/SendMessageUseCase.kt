package com.isha.muzzchat.domain.usecase

import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.repository.MessageRepository

class SendMessageUseCase(
    private val repository: MessageRepository,
    private val clock: () -> Long = System::currentTimeMillis
) {
    suspend operator fun invoke(text: String): Boolean {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return false
        repository.sendMessage(
            Message(
                id = 0, // Assigned by storage.
                text = trimmed,
                timestamp = clock(),
                isFromMe = true
            )
        )
        return true
    }
}
