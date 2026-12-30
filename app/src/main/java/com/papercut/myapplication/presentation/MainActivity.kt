package com.papercut.myapplication.presentation

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.SearchView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.papercut.myapplication.R
import com.papercut.myapplication.databinding.ActivityMainBinding
import com.papercut.myapplication.presentation.adapters.CarAdapter
import com.papercut.myapplication.presentation.viewmodels.CarCatalogViewModel
import com.papercut.myapplication.utils.SessionManager

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: CarCatalogViewModel by viewModels()
    private lateinit var sessionManager: SessionManager
    private lateinit var carAdapter: CarAdapter
    private lateinit var toggle: ActionBarDrawerToggle

    private var selectedCategory = "All"
    private var searchQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        sessionManager = SessionManager(this)

        setupDrawer()
        setupBottomNav()

        val currentUser = sessionManager.getUser()
        if (currentUser != null) {
            val headerView = binding.navView.getHeaderView(0)
            headerView.findViewById<TextView>(R.id.tvHeaderName).text = currentUser.name
            headerView.findViewById<TextView>(R.id.tvHeaderEmail).text = currentUser.email
        }

        setupRecyclerView()
        setupListeners()

        viewModel.cars.observe(this) { cars ->
            carAdapter.updateData(cars)
        }

        viewModel.loadCars()
    }

    private fun setupDrawer() {
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navView.setNavigationItemSelectedListener { menuItem ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // Already home
                }
                R.id.nav_bookings -> startActivity(Intent(this, BookingsActivity::class.java))
                R.id.nav_favorites -> startActivity(Intent(this, FavoritesActivity::class.java))
                R.id.nav_messages -> startActivity(Intent(this, MessagesActivity::class.java))
                R.id.nav_notifications -> startActivity(Intent(this, NotificationsActivity::class.java))
                R.id.nav_owner_center -> startActivity(Intent(this, OwnerDashboardActivity::class.java))
                R.id.nav_driver_center -> startActivity(Intent(this, DriverDashboardActivity::class.java))
                R.id.nav_admin -> startActivity(Intent(this, AdminActivity::class.java))
                R.id.nav_profile -> startActivity(Intent(this, ProfileActivity::class.java))
                R.id.nav_logout -> performLogout()
            }
            true
        }
    }

    private fun setupBottomNav() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_bottom_home -> true
                R.id.nav_bottom_bookings -> {
                    startActivity(Intent(this, BookingsActivity::class.java))
                    true
                }
                R.id.nav_bottom_favorites -> {
                    startActivity(Intent(this, FavoritesActivity::class.java))
                    true
                }
                R.id.nav_bottom_messages -> {
                    startActivity(Intent(this, MessagesActivity::class.java))
                    true
                }
                R.id.nav_bottom_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun performLogout() {
        sessionManager.logout()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun setupRecyclerView() {
        carAdapter = CarAdapter(emptyList()) { car ->
            val intent = Intent(this, CarDetailActivity::class.java).apply {
                putExtra("car_id", car.id)
            }
            startActivity(intent)
        }
        binding.rvCars.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = carAdapter
        }
    }

    private fun setupListeners() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchQuery = query ?: ""
                viewModel.filterCars(selectedCategory, searchQuery)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                searchQuery = newText ?: ""
                viewModel.filterCars(selectedCategory, searchQuery)
                return true
            }
        })

        binding.chipGroupCategories.setOnCheckedChangeListener { _, checkedId ->
            selectedCategory = when (checkedId) {
                binding.chipSuv.id -> "SUV"
                binding.chipSedan.id -> "Sedan"
                binding.chipLuxury.id -> "Luxury"
                binding.chipEconomy.id -> "Economy"
                else -> "All"
            }
            viewModel.filterCars(selectedCategory, searchQuery)
        }

        binding.fabBookings.setOnClickListener {
            startActivity(Intent(this, BookingsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadCars()
        binding.bottomNavigation.selectedItemId = R.id.nav_bottom_home
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) {
            return true
        }
        if (item.itemId == R.id.action_logout) {
            performLogout()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            @Suppress("DEPRECATION")
            super.onBackPressed()
        }
    }
}
