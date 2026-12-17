package com.isha.muzzchat.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.isha.muzzchat.domain.model.Message

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val text: String,
    val timestamp: Long,
    val isFromMe: Boolean
)

fun MessageEntity.toDomain(): Message =
    Message(id = id, text = text, timestamp = timestamp, isFromMe = isFromMe)

fun Message.toEntity(): MessageEntity =
    MessageEntity(id = id, text = text, timestamp = timestamp, isFromMe = isFromMe)
