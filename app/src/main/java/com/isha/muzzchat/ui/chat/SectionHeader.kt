package com.isha.muzzchat.ui.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import com.isha.muzzchat.ui.theme.Dimens
import com.isha.muzzchat.ui.theme.MuzzChatTheme

@Composable
fun SectionHeader(label: String, modifier: Modifier = Modifier) {
    val day = label.substringBefore(' ')
    val time = label.substringAfter(' ', missingDelimiterValue = "")
    val muted = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = Dimens.alphaMuted)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.spacingM),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(day) }
                if (time.isNotEmpty()) {
                    append(" ")
                    withStyle(SpanStyle(color = muted)) { append(time) }
                }
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = Dimens.alphaTick)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SectionHeaderPreview() {
    MuzzChatTheme { SectionHeader(label = "Thursday 11:59") }
}
