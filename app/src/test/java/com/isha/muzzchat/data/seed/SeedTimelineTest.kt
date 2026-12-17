package com.isha.muzzchat.data.seed

import com.isha.muzzchat.domain.mapper.ChatTimelineMapper
import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.MessageSpacing
import org.junit.Assert.assertEquals
import org.junit.Test

class SeedTimelineTest {

    // Thursday 17 Dec 2026, 11:59 Europe/London.
    private val now = 1_797_508_740_000L

    @Test
    fun `seed shows two sections with one tight pair`() {
        val items = ChatTimelineMapper.map(seedMessages(now))

        val headers = items.filterIsInstance<ChatDisplayItem.SectionHeader>()
        assertEquals(listOf("Thursday 08:59", "Thursday 11:54"), headers.map { it.label })

        val spacings = items.filterIsInstance<ChatDisplayItem.MessageItem>().map { it.spacingAfter }
        assertEquals(1, spacings.count { it == MessageSpacing.TIGHT })
    }
}
