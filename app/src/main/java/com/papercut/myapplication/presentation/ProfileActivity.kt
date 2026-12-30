package com.papercut.myapplication.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.papercut.myapplication.databinding.ActivityProfileBinding
import com.papercut.myapplication.utils.SessionManager

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        val user = sessionManager.getUser()

        if (user != null) {
            binding.tvProfileName.text = user.name
            binding.tvProfileEmail.text = user.email
            binding.tvProfileRole.text = "Role: ${user.role.replaceFirstChar { it.uppercase() }}"
        }

        binding.btnPersonalInfo.setOnClickListener {
            Toast.makeText(this, "Personal Info: Name, Email & Phone editable.", Toast.LENGTH_SHORT).show()
        }

        binding.btnVerificationCenter.setOnClickListener {
            Toast.makeText(this, "Verification Center: Government ID Verified ✓", Toast.LENGTH_SHORT).show()
        }

        binding.btnDriverDocuments.setOnClickListener {
            Toast.makeText(this, "Driver Documents: Driver License Verified (DL-98765)", Toast.LENGTH_SHORT).show()
        }

        binding.btnPaymentMethods.setOnClickListener {
            Toast.makeText(this, "Payment Methods: Visa ending in 4242 & Wallet Balance ($250.00)", Toast.LENGTH_LONG).show()
        }

        binding.btnSecurityCenter.setOnClickListener {
            Toast.makeText(this, "Security Center: Password updated & Biometric Authentication enabled.", Toast.LENGTH_LONG).show()
        }

        binding.btnPreferences.setOnClickListener {
            Toast.makeText(this, "Preferences: Midnight Navy & Electric Orange Theme active. Push notifications enabled.", Toast.LENGTH_LONG).show()
        }
    }
}
