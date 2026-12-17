package com.isha.muzzchat.ui.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.isha.muzzchat.domain.model.ChatDisplayItem
import com.isha.muzzchat.domain.model.MessageSpacing
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme

@Composable
fun ChatScreen(
    uiState: ChatUiState,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
    modifier: Modifier = Modifier
) {
    val displayItems = uiState.displayItems
    val listState = rememberLazyListState()

    val keyboardVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
    LaunchedEffect(keyboardVisible) {
        if (keyboardVisible && displayItems.isNotEmpty()) {
            listState.animateScrollToItem(displayItems.lastIndex, Int.MAX_VALUE)
        }
    }

    LaunchedEffect(displayItems.size) {
        if (displayItems.isNotEmpty()) {
            listState.animateScrollToItem(displayItems.lastIndex)
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = { ChatTopBar(contactName = uiState.contactName) },
        bottomBar = {
            MessageInputBar(
                text = uiState.inputText, onTextChange = onInputChange, onSend = onSend
            )
        }) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = Dimens.spacingL)
            ) {
                itemsIndexed(
                    items = displayItems, key = { _, item ->
                        when (item) {
                            is ChatDisplayItem.SectionHeader -> "header-${item.timestamp}"
                            is ChatDisplayItem.MessageItem -> "message-${item.message.id}"
                        }
                    }) { index, item ->
                    when (item) {
                        is ChatDisplayItem.SectionHeader -> SectionHeader(label = item.label)
                        is ChatDisplayItem.MessageItem -> {
                            MessageBubble(message = item.message)
                            val nextIsMessage =
                                displayItems.getOrNull(index + 1) is ChatDisplayItem.MessageItem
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

@Preview(showBackground = true)
@Composable
private fun ChatScreenPreview() {
    MuzzChatTheme {
        ChatScreen(uiState = ChatUiState(), onInputChange = {}, onSend = {})
    }
}
