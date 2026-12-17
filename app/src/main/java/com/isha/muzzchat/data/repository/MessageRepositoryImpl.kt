package com.isha.muzzchat.data.repository

import com.isha.muzzchat.data.local.MessageDao
import com.isha.muzzchat.data.local.toDomain
import com.isha.muzzchat.data.local.toEntity
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Room-backed [MessageRepository]. The single source of truth for
 * messages: every read and write passes through here
 */
class MessageRepositoryImpl(
    private val dao: MessageDao
) : MessageRepository {

    override fun observeMessages(): Flow<List<Message>> =
        dao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun sendMessage(message: Message) {
        dao.insert(message.toEntity())
    }

    override suspend fun seedIfEmpty(messages: List<Message>) {
        if (dao.count() == 0) {
            dao.insertAll(messages.map { it.toEntity() })
        }
    }
}
