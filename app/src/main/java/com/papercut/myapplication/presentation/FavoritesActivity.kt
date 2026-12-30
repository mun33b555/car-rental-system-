package com.papercut.myapplication.presentation

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.databinding.ActivityFavoritesBinding
import com.papercut.myapplication.presentation.adapters.CarAdapter
import com.papercut.myapplication.utils.SessionManager

class FavoritesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFavoritesBinding
    private lateinit var repository: CarRentalRepository
    private lateinit var sessionManager: SessionManager
    private lateinit var carAdapter: CarAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = CarRentalRepository(this)
        sessionManager = SessionManager(this)

        setSupportActionBar(binding.toolbarFavorites)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarFavorites.setNavigationOnClickListener { finish() }

        val user = sessionManager.getUser()
        val userId = user?.id ?: 2L

        val favoriteCars = repository.getFavoritesForUser(userId)
        carAdapter = CarAdapter(favoriteCars) { car ->
            val intent = Intent(this, CarDetailActivity::class.java).apply {
                putExtra("car_id", car.id)
            }
            startActivity(intent)
        }

        binding.rvFavorites.apply {
            layoutManager = LinearLayoutManager(this@FavoritesActivity)
            adapter = carAdapter
        }
    }
}
