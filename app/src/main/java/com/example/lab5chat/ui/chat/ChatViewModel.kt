package com.example.lab5chat.ui.chat

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import com.example.lab5chat.data.database.ChatDatabase

class ChatViewModel(application: Application) : AndroidViewModel(application) {

    private val messageDao = ChatDatabase.getDatabase(application).messageDao()
    val messages = messageDao.getAllMessages().asLiveData()
}
