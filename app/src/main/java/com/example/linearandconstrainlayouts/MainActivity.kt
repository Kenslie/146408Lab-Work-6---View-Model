package com.example.linearandconstrainlayouts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private val viewModel: TenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val firstNameEditText = findViewById<EditText>(R.id.editTextFirstName)


        val secondNameEditText = findViewById<EditText>(R.id.editTextText3)
        val apartmentEditText = findViewById<EditText>(R.id.ApartmentNumber)

        val addTenantButton = findViewById<Button>(R.id.button9)
        val outputTextView = findViewById<TextView>(R.id.textView8)
        val openSecondActivity = findViewById<Button>(R.id.WelcomeScreen)

        // Observe LiveData from ViewModel
        viewModel.firstName.observe(this) { name ->
            outputTextView.text = "Name: $name"
        }

        // Add Tenant button updates ViewModel
        addTenantButton.setOnClickListener {
            val firstNameInput = firstNameEditText.text.toString()
            viewModel.setFirstName(firstNameInput)
        }

        // 2. 🚀 IMPLEMENT LAB REQUIREMENT: Pass all three values to SecondActivity
        openSecondActivity.setOnClickListener {
            val firstNameInput = firstNameEditText.text.toString()
            val secondNameInput = secondNameEditText.text.toString()
            val apartmentInput = apartmentEditText.text.toString()

            val intent = Intent(this, SecondActivity::class.java)


            intent.putExtra("TENANT_NAME", firstNameInput)
            intent.putExtra("TENANT_SECOND_NAME", secondNameInput)
            intent.putExtra("TENANT_APARTMENT", apartmentInput)

            startActivity(intent)
        }
    }
}