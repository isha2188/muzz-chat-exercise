package com.isha.muzzchat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.isha.muzzchat.R
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme
import com.isha.muzzchat.ui.theme.NameSlateNavy

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatTopBar(contactName: String, modifier: Modifier = Modifier) {
    TopAppBar(modifier = modifier, title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(Dimens.avatarSize)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = contactName.trim().firstOrNull()?.uppercase() ?: "?",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(Modifier.width(Dimens.spacingM))
            Text(
                text = contactName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = NameSlateNavy,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }, navigationIcon = {
        IconButton(
            onClick = { /* Visual only: single-activity app (Requirement 1) */ },
            modifier = Modifier.size(Dimens.touchTarget)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = stringResource(R.string.back),
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(Dimens.iconSizeXLarge)
            )
        }
    }, actions = {
        IconButton(
            onClick = { /* Visual only: no menu actions in scope */ },
            modifier = Modifier.size(Dimens.touchTarget)
        ) {
            Icon(
                imageVector = Icons.Filled.MoreHoriz,
                contentDescription = stringResource(R.string.more_options),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = Dimens.alphaSubtleIcon),
                modifier = Modifier.size(Dimens.iconSizeLarge)
            )
        }
    })
}

@Preview(showBackground = true)
@Composable
private fun ChatTopBarPreview() {
    MuzzChatTheme { ChatTopBar(contactName = "Sarah") }
}