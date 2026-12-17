package com.isha.muzzchat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.isha.muzzchat.ui.chat.ChatScreen
import com.isha.muzzchat.ui.chat.ChatViewModel
import com.isha.muzzchat.ui.theme.MuzzChatTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as MuzzChatApplication).container
        enableEdgeToEdge()
        setContent {
            MuzzChatTheme {
                val chatViewModel: ChatViewModel = viewModel(
                    factory = ChatViewModel.factory(
                        observeTimeline = container.observeChatTimeline,
                        sendMessage = container.sendMessage,
                        simulateReply = container.simulateReply,
                        seedConversation = container::seedConversation
                    )
                )
                val uiState by chatViewModel.uiState.collectAsStateWithLifecycle()
                ChatScreen(
                    uiState = uiState,
                    onInputChange = chatViewModel::onInputChange,
                    onSend = chatViewModel::onSend
                )
            }
        }
    }
}