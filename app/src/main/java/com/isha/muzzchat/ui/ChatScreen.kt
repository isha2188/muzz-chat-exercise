package com.isha.muzzchat.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.isha.muzzchat.domain.ChatDisplayItem
import com.isha.muzzchat.domain.ChatTimelineMapper
import com.isha.muzzchat.domain.Message
import com.isha.muzzchat.domain.MessageSpacing
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme

@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    val messages = remember {
        mutableStateListOf<Message>().apply { addAll(seedMessages()) }
    }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    // Domain decides the rows (headers + spacing); this screen only renders.
    val displayItems = ChatTimelineMapper.map(messages)

    fun sendMessage() {
        val trimmed = inputText.trim()
        if (trimmed.isNotEmpty()) {
            messages.add(
                Message(id = (messages.maxOfOrNull { it.id } ?: 0) + 1,
                text = trimmed,
                timestamp = System.currentTimeMillis(),
                isFromMe = true))
            inputText = ""
        }
    }

    LaunchedEffect(displayItems.size) {
        if (displayItems.isNotEmpty()) {
            listState.animateScrollToItem(displayItems.lastIndex)
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = { ChatTopBar(contactName = "Sarah") },
        bottomBar = {
            MessageInputBar(
                text = inputText,
                onTextChange = { inputText = it },
                onSend = { sendMessage() }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize()
                    .padding(vertical = Dimens.spacingL)
            ) {
                itemsIndexed(
                    items = displayItems,
                    key = { _, item ->
                        when (item) {
                            is ChatDisplayItem.SectionHeader -> "header-${item.timestamp}"
                            is ChatDisplayItem.MessageItem -> "message-${item.message.id}"
                        }
                    }
                ) { index, item ->
                    when (item) {
                        is ChatDisplayItem.SectionHeader -> SectionHeader(label = item.label)
                        is ChatDisplayItem.MessageItem -> {
                            MessageBubble(message = item.message)
                            val nextIsMessage = displayItems.getOrNull(index + 1) is ChatDisplayItem.MessageItem
                            if (nextIsMessage) {
                                Spacer(
                                    Modifier.height(
                                        when (item.spacingAfter) {
                                            MessageSpacing.NORMAL -> Dimens.spacingNormal
                                            MessageSpacing.TIGHT -> Dimens.spacingTight
                                        }
                                    )
                                )
                            }
                        }
                    }
                }
            }
            BarEdgeShadow(fromTop = true, modifier = Modifier.align(Alignment.TopCenter))
            BarEdgeShadow(fromTop = false, modifier = Modifier.align(Alignment.BottomCenter))
        }
    }
}

private fun seedMessages(): List<Message> {
    val now = System.currentTimeMillis()
    val minute = 60_000L
    return listOf(
        Message(id = 1, text = "Hi! How are you?", timestamp = now - 180 * minute, isFromMe = false),
        Message(id = 2, text = "I'm good, thanks!", timestamp = now - 179 * minute, isFromMe = true),
        Message(id = 3, text = "Great to hear.", timestamp = now - 178 * minute, isFromMe = false),
        Message(id = 4, text = "Wowsa sounds fun", timestamp = now - 5 * minute, isFromMe = false),
        Message(
            id = 5,
            text = "Yeh for sure that works. What time do you think?",
            timestamp = now - 5 * minute + 10_000L,
            isFromMe = false
        ),
        Message(
            id = 6,
            text = "Does 7pm work for you? I've got to go pick up my little brother first from a party",
            timestamp = now - 4 * minute,
            isFromMe = true
        ),
        Message(id = 7, text = "Ok cool!", timestamp = now - 3 * minute, isFromMe = false)
    )
}

@Preview(showBackground = true)
@Composable
private fun ChatScreenPreview() {
    MuzzChatTheme { ChatScreen() }
}