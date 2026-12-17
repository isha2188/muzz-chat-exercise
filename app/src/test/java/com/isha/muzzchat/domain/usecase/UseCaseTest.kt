package com.isha.muzzchat.domain.usecase

import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** In-memory fake: the domain is tested without Room or Android. */
private class FakeMessageRepository : MessageRepository {
    val messages = MutableStateFlow<List<Message>>(emptyList())
    private var nextId = 1

    override fun observeMessages(): Flow<List<Message>> = messages

    override suspend fun sendMessage(message: Message) {
        messages.value = messages.value + message.copy(id = nextId++)
    }

    override suspend fun seedIfEmpty(messages: List<Message>) {
        if (this.messages.value.isEmpty()) {
            this.messages.value = messages.map { it.copy(id = nextId++) }
        }
    }
}

class UseCaseTest {

    @Test
    fun `send trims text and stores my message`() = runTest {
        val repository = FakeMessageRepository()
        val send = SendMessageUseCase(repository, clock = { 1_000L })

        assertTrue(send("  hello  "))

        val stored = repository.messages.value.single()
        assertEquals("hello", stored.text)
        assertEquals(1_000L, stored.timestamp)
        assertTrue(stored.isFromMe)
    }

    @Test
    fun `send rejects blank text`() = runTest {
        val repository = FakeMessageRepository()
        val send = SendMessageUseCase(repository, clock = { 1_000L })

        assertFalse(send("   "))
        assertTrue(repository.messages.value.isEmpty())
    }

    @Test
    fun `reply cycle follows Sarah's existing message count`() = runTest {
        val repository = FakeMessageRepository()
        repository.seedIfEmpty(
            listOf(
                Message(id = 0, text = "one", timestamp = 1L, isFromMe = false),
                Message(id = 0, text = "two", timestamp = 2L, isFromMe = false)
            )
        )
        val simulate = SimulateReplyUseCase(repository, clock = { 3_000L })

        simulate(repository.messages.value)

        val reply = repository.messages.value.last()
        assertEquals(SimulateReplyUseCase.REPLIES[2], reply.text)
        assertFalse(reply.isFromMe)
    }

    @Test
    fun `timeline maps stored messages to display rows`() = runTest {
        val repository = FakeMessageRepository()
        repository.seedIfEmpty(
            listOf(Message(id = 0, text = "hi", timestamp = 1_797_508_740_000L, isFromMe = false))
        )
        val observe = ObserveChatTimelineUseCase(repository)

        val rows = observe().first()

        assertEquals(2, rows.size)
        assertTrue(rows[0] is ChatDisplayItem.SectionHeader)
        assertTrue(rows[1] is ChatDisplayItem.MessageItem)
    }

    @Test
    fun `seed runs once only`() = runTest {
        val repository = FakeMessageRepository()
        val seed = listOf(Message(id = 0, text = "hi", timestamp = 1L, isFromMe = false))

        repository.seedIfEmpty(seed)
        repository.seedIfEmpty(seed)

        assertEquals(1, repository.messages.value.size)
    }
}
