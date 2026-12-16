package com.isha.muzzchat.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.isha.muzzchat.domain.Message
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme

@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    val messages = remember {
        mutableStateListOf(
            Message(1, "Hi! How are you?", 0L, false),
            Message(2, "I'm good, thanks!", 0L, true),
            Message(3, "Great to hear.", 0L, false)
        )
    }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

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

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    Scaffold(modifier = modifier, topBar = { ChatTopBar(contactName = "Sarah") }, bottomBar = {
        MessageInputBar(
            text = inputText,
            onTextChange = { inputText = it },
            onSend = { sendMessage() })
    }) { innerPadding ->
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
                items(messages, key = { it.id }) { message ->
                    MessageBubble(message)
                }
            }
            BarEdgeShadow(fromTop = true, modifier = Modifier.align(Alignment.TopCenter))
            BarEdgeShadow(fromTop = false, modifier = Modifier.align(Alignment.BottomCenter))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatScreenPreview() {
    MuzzChatTheme { ChatScreen() }
}