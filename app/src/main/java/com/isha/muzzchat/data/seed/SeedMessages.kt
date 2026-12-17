package com.isha.muzzchat.data.seed

import com.isha.muzzchat.domain.model.Message

fun seedMessages(nowMillis: Long): List<Message> {
    val minute = 60_000L
    return listOf(
        Message(id = 0, text = "Hi! How are you?", timestamp = nowMillis - 180 * minute, isFromMe = false),
        Message(id = 0, text = "I'm good, thanks!", timestamp = nowMillis - 179 * minute, isFromMe = true),
        Message(id = 0, text = "Great to hear.", timestamp = nowMillis - 178 * minute, isFromMe = false),
        Message(id = 0, text = "Wowsa sounds fun", timestamp = nowMillis - 5 * minute, isFromMe = false),
        Message(
            id = 0,
            text = "Yeh for sure that works. What time do you think?",
            timestamp = nowMillis - 5 * minute + 10_000L,
            isFromMe = false
        ),
        Message(
            id = 0,
            text = "Does 7pm work for you? I've got to go pick up my little brother first from a party",
            timestamp = nowMillis - 4 * minute,
            isFromMe = true
        ),
        Message(id = 0, text = "Ok cool!", timestamp = nowMillis - 3 * minute, isFromMe = false)
    )
}
