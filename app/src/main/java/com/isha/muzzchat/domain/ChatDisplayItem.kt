package com.isha.muzzchat.domain

/**
One row of the chat timeline as the UI should render it.
 */
sealed interface ChatDisplayItem {

    data class SectionHeader(
        val label: String,
        val timestamp: Long
    ) : ChatDisplayItem

    data class MessageItem(
        val message: Message,
        val spacingAfter: MessageSpacing
    ) : ChatDisplayItem
}

/** Gap below a message, decided by the spacing rule in [ChatTimelineMapper]. */
enum class MessageSpacing {
    NORMAL,
    TIGHT
}
