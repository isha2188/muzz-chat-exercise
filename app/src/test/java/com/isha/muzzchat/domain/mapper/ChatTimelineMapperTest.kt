package com.isha.muzzchat.domain.mapper

import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.model.MessageSpacing
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.ZoneId

/**
 * Boundary tests for the two rules in [ChatTimelineMapper]:
 * small spacing (same user, < 20 seconds) and sectioning (> 1 hour).
 */
class ChatTimelineMapperTest {

    private val zone: ZoneId = ZoneId.of("Europe/London")

    // Thursday 17 Dec 2026, 11:59 in London.
    private val thursday1159 = 1_797_508_740_000L

    private fun message(
        id: Int,
        timestamp: Long,
        isFromMe: Boolean = false,
        text: String = "Message $id"
    ) = Message(id = id, text = text, timestamp = timestamp, isFromMe = isFromMe)

    private fun List<ChatDisplayItem>.messageItems() =
        filterIsInstance<ChatDisplayItem.MessageItem>()

    private fun List<ChatDisplayItem>.headers() =
        filterIsInstance<ChatDisplayItem.SectionHeader>()

    @Test
    fun `empty list maps to empty timeline`() {
        assertTrue(ChatTimelineMapper.map(emptyList(), zone).isEmpty())
    }

    @Test
    fun `first message always gets a section header`() {
        val items = ChatTimelineMapper.map(listOf(message(1, thursday1159)), zone)

        assertEquals(1, items.headers().size)
        assertEquals("Thursday 11:59", items.headers().single().label)
        assertTrue(items.first() is ChatDisplayItem.SectionHeader)
    }

    @Test
    fun `gap over one hour starts a new section`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159),
                message(2, thursday1159 + 3_600_001L)
            ),
            zone
        )

        assertEquals(2, items.headers().size)
    }

    @Test
    fun `gap of exactly one hour does not start a new section`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159),
                message(2, thursday1159 + 3_600_000L)
            ),
            zone
        )

        assertEquals(1, items.headers().size)
    }

    @Test
    fun `same sender within 20 seconds gets tight spacing`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159, isFromMe = true),
                message(2, thursday1159 + 19_999L, isFromMe = true)
            ),
            zone
        )

        assertEquals(MessageSpacing.TIGHT, items.messageItems()[0].spacingAfter)
    }

    @Test
    fun `same sender at exactly 20 seconds gets normal spacing`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159, isFromMe = true),
                message(2, thursday1159 + 20_000L, isFromMe = true)
            ),
            zone
        )

        assertEquals(MessageSpacing.NORMAL, items.messageItems()[0].spacingAfter)
    }

    @Test
    fun `different sender within 20 seconds gets normal spacing`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159, isFromMe = false),
                message(2, thursday1159 + 5_000L, isFromMe = true)
            ),
            zone
        )

        assertEquals(MessageSpacing.NORMAL, items.messageItems()[0].spacingAfter)
    }

    @Test
    fun `same sender after 20 seconds gets normal spacing`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(1, thursday1159, isFromMe = false),
                message(2, thursday1159 + 60_000L, isFromMe = false)
            ),
            zone
        )

        assertEquals(MessageSpacing.NORMAL, items.messageItems()[0].spacingAfter)
    }

    @Test
    fun `last message always gets normal spacing`() {
        val items = ChatTimelineMapper.map(
            listOf(message(1, thursday1159, isFromMe = true)),
            zone
        )

        assertEquals(MessageSpacing.NORMAL, items.messageItems().single().spacingAfter)
    }

    @Test
    fun `unsorted input is ordered chronologically`() {
        val items = ChatTimelineMapper.map(
            listOf(
                message(2, thursday1159 + 10_000L),
                message(1, thursday1159)
            ),
            zone
        )

        assertEquals(listOf(1, 2), items.messageItems().map { it.message.id })
        assertEquals(MessageSpacing.TIGHT, items.messageItems()[0].spacingAfter)
    }
}
