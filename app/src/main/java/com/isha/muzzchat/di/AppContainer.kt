package com.isha.muzzchat.di

import android.content.Context
import androidx.room.Room
import com.isha.muzzchat.data.local.ChatDatabase
import com.isha.muzzchat.data.repository.MessageRepositoryImpl
import com.isha.muzzchat.data.seed.seedMessages
import com.isha.muzzchat.domain.repository.MessageRepository
import com.isha.muzzchat.domain.usecase.ObserveChatTimelineUseCase
import com.isha.muzzchat.domain.usecase.SendMessageUseCase
import com.isha.muzzchat.domain.usecase.SimulateReplyUseCase

class AppContainer(context: Context) {

    private val database: ChatDatabase = Room.databaseBuilder(
        context.applicationContext,
        ChatDatabase::class.java,
        "muzz-chat.db"
    ).build()

    val messageRepository: MessageRepository =
        MessageRepositoryImpl(database.messageDao())

    val observeChatTimeline = ObserveChatTimelineUseCase(messageRepository)
    val sendMessage = SendMessageUseCase(messageRepository)
    val simulateReply = SimulateReplyUseCase(messageRepository)

    suspend fun seedConversation() {
        messageRepository.seedIfEmpty(seedMessages(System.currentTimeMillis()))
    }
}
