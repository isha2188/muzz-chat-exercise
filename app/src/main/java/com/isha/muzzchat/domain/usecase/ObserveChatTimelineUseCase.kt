package com.isha.muzzchat.domain.usecase

import com.isha.muzzchat.domain.mapper.ChatTimelineMapper
import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ObserveChatTimelineUseCase(
    private val repository: MessageRepository
) {
    operator fun invoke(): Flow<List<ChatDisplayItem>> =
        repository.observeMessages().map { messages -> ChatTimelineMapper.map(messages) }
}
