package com.papercut.myapplication.presentation

import android.R
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.databinding.ActivityNotificationsBinding
import com.papercut.myapplication.domain.Notification
import com.papercut.myapplication.utils.SessionManager

class NotificationsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotificationsBinding
    private lateinit var repository: CarRentalRepository
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = CarRentalRepository(this)
        sessionManager = SessionManager(this)

        setSupportActionBar(binding.toolbarNotifications)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarNotifications.setNavigationOnClickListener { finish() }

        val user = sessionManager.getUser()
        val userId = user?.id ?: 2L

        val notifications = repository.getNotificationsForUser(userId)
        val adapter = NotificationAdapter(notifications)
        binding.rvNotifications.layoutManager = LinearLayoutManager(this)
        binding.rvNotifications.adapter = adapter
    }
}

class NotificationAdapter(private val list: List<Notification>) : RecyclerView.Adapter<NotificationAdapter.NotifViewHolder>() {
    class NotifViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.text1)
        val tvMessage: TextView = view.findViewById(R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.simple_list_item_2, parent, false)
        return NotifViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotifViewHolder, position: Int) {
        val n = list[position]
        holder.tvTitle.text = n.title
        holder.tvMessage.text = "${n.message} (${n.timestamp})"
    }

    override fun getItemCount(): Int = list.size
}
