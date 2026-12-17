package com.isha.muzzchat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.tooling.preview.Preview
import com.isha.muzzchat.domain.model.Message
import com.isha.muzzchat.R
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme

@Composable
fun MessageBubble(message: Message, modifier: Modifier = Modifier) {
    val containerWidthDp = with(LocalDensity.current) {
        LocalWindowInfo.current.containerSize.width.toDp()
    }
    val maxBubbleWidth = containerWidthDp * Dimens.bubbleMaxWidthFraction

    val shape = if (message.isFromMe) {
        RoundedCornerShape(
            topStart = Dimens.bubbleCorner,
            topEnd = Dimens.bubbleCorner,
            bottomStart = Dimens.bubbleCorner,
            bottomEnd = Dimens.bubbleCornerTail
        )
    } else {
        RoundedCornerShape(
            topStart = Dimens.bubbleCorner,
            topEnd = Dimens.bubbleCorner,
            bottomStart = Dimens.bubbleCornerTail,
            bottomEnd = Dimens.bubbleCorner
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.spacingL),
        contentAlignment = if (message.isFromMe) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .widthIn(max = maxBubbleWidth)
                .clip(shape)
                .background(
                    if (message.isFromMe) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surfaceVariant
                )
                .padding(Dimens.bubblePadding),
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyLarge,
                color = if (message.isFromMe) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f, fill = false)
            )
            if (message.isFromMe) {
                Spacer(Modifier.width(Dimens.spacingXs))
                Icon(
                    imageVector = Icons.Filled.DoneAll,
                    contentDescription = stringResource(R.string.message_delivered),
                    tint = MaterialTheme.colorScheme.onPrimary.copy(alpha = Dimens.alphaTick),
                    modifier = Modifier.size(Dimens.tickIconSize)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MessageBubblePreview() {
    MuzzChatTheme { MessageBubble(message = Message(1, "Does 7pm work for you?", 0L, true)) }
}