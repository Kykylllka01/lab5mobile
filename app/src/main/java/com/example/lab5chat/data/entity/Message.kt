package com.example.lab5chat.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val authorName: String,
    val text: String,
    val photoUri: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
