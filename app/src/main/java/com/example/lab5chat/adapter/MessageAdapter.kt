package com.example.lab5chat.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.lab5chat.R
import com.example.lab5chat.data.entity.Message
import java.io.File

class MessageAdapter : ListAdapter<Message, MessageAdapter.MessageViewHolder>(MessageDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val authorName: TextView = itemView.findViewById(R.id.author_name)
        private val messageText: TextView = itemView.findViewById(R.id.message_text)
        private val messagePhoto: ImageView = itemView.findViewById(R.id.message_photo)

        fun bind(message: Message) {
            authorName.text = message.authorName
            messageText.text = message.text

            if (message.photoUri != null && message.photoUri.isNotEmpty()) {
                messagePhoto.visibility = View.VISIBLE
                val file = File(message.photoUri.replace("file://", ""))
                if (file.exists()) {
                    messagePhoto.setImageURI(Uri.fromFile(file))
                }
            } else {
                messagePhoto.visibility = View.GONE
            }
        }
    }

    private class MessageDiffCallback : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem == newItem
        }
    }
}
