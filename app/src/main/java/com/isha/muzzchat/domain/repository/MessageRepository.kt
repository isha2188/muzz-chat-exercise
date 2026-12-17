package com.isha.muzzchat.domain.repository

import com.isha.muzzchat.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface MessageRepository {

    fun observeMessages(): Flow<List<Message>>

    suspend fun sendMessage(message: Message)

    suspend fun seedIfEmpty(messages: List<Message>)
}
