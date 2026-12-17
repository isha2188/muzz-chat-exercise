package com.isha.muzzchat.domain.usecase

import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.repository.MessageRepository

class SimulateReplyUseCase(
    private val repository: MessageRepository,
    private val clock: () -> Long = System::currentTimeMillis
) {
    suspend operator fun invoke(currentMessages: List<Message>) {
        val sarahCount = currentMessages.count { !it.isFromMe }
        val reply = REPLIES[sarahCount % REPLIES.size]
        repository.sendMessage(
            Message(
                id = 0, // Assigned by storage.
                text = reply,
                timestamp = clock(),
                isFromMe = false
            )
        )
    }

    companion object {
        val REPLIES = listOf(
            "That sounds good!",
            "Haha, tell me more",
            "Ok cool!",
            "What are you up to today?",
            "Yeh for sure that works."
        )
    }
}
