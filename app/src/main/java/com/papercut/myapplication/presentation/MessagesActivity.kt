package com.papercut.myapplication.presentation

import android.R
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.databinding.ActivityMessagesBinding
import com.papercut.myapplication.domain.Message
import com.papercut.myapplication.utils.SessionManager

class MessagesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMessagesBinding
    private lateinit var repository: CarRentalRepository
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMessagesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = CarRentalRepository(this)
        sessionManager = SessionManager(this)

        setSupportActionBar(binding.toolbarMessages)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarMessages.setNavigationOnClickListener { finish() }

        val user = sessionManager.getUser()
        val userId = user?.id ?: 2L
        val userName = user?.name ?: "Customer"

        loadMessages(userId)

        binding.btnSendMessage.setOnClickListener {
            val text = binding.etMessageInput.text.toString().trim()
            if (text.isNotEmpty()) {
                repository.sendMessage(userId, userName, 1L, text)
                binding.etMessageInput.setText("")
                loadMessages(userId)
                Toast.makeText(this, "Message sent!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadMessages(userId: Long) {
        val messages = repository.getMessagesForUser(userId)
        val adapter = MessageAdapter(messages)
        binding.rvMessages.layoutManager = LinearLayoutManager(this)
        binding.rvMessages.adapter = adapter
    }
}

class MessageAdapter(private val messages: List<Message>) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {
    class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSender: TextView = view.findViewById(R.id.text1)
        val tvBody: TextView = view.findViewById(R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.simple_list_item_2, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val msg = messages[position]
        holder.tvSender.text = "${msg.senderName} • ${msg.timestamp}"
        holder.tvBody.text = msg.messageText
    }

    override fun getItemCount(): Int = messages.size
}
