package com.isha.muzzchat.domain.mapper

import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.domain.model.MessageSpacing
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Turns the raw message list into the rows the chat screen renders.
 */
object ChatTimelineMapper {

    const val TIGHT_SPACING_WINDOW_MS = 20_000L

    const val SECTION_GAP_MS = 3_600_000L

    private val headerFormatter: DateTimeFormatter =
        DateTimeFormatter.ofPattern("EEEE HH:mm", Locale.UK)

    fun map(
        messages: List<Message>,
        zoneId: ZoneId = ZoneId.systemDefault()
    ): List<ChatDisplayItem> {
        if (messages.isEmpty()) return emptyList()
        val sorted = messages.sortedWith(compareBy({ it.timestamp }, { it.id }))

        val items = mutableListOf<ChatDisplayItem>()

        sorted.forEachIndexed { index, message ->
            val previous = sorted.getOrNull(index - 1)
            val needsHeader = previous == null ||
                message.timestamp - previous.timestamp > SECTION_GAP_MS
            if (needsHeader) {
                items += ChatDisplayItem.SectionHeader(
                    label = formatHeader(message.timestamp, zoneId),
                    timestamp = message.timestamp
                )
            }

            val next = sorted.getOrNull(index + 1)
            val spacingAfter = if (
                next != null &&
                next.isFromMe == message.isFromMe &&
                next.timestamp - message.timestamp < TIGHT_SPACING_WINDOW_MS
            ) {
                MessageSpacing.TIGHT
            } else {
                MessageSpacing.NORMAL
            }
            items += ChatDisplayItem.MessageItem(message, spacingAfter)
        }
        return items
    }

    private fun formatHeader(timestamp: Long, zoneId: ZoneId): String =
        Instant.ofEpochMilli(timestamp).atZone(zoneId).format(headerFormatter)
}
