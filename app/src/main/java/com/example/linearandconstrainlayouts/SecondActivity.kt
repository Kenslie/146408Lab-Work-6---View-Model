package com.example.linearandconstrainlayouts

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.linearandconstrainlayouts.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding
    // Instantiates the ViewModel, making it lifecycle-aware
    private val viewModel: TenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // DataBinding setup
        binding = ActivitySecondBinding.inflate(layoutInflater)
        binding.viewModel = viewModel // Links the XML variable 'viewModel' to the actual instance
        binding.lifecycleOwner = this // Required for LiveData observation

        setContentView(binding.root)


        viewModel.setFirstName(intent.getStringExtra("TENANT_NAME"))
        viewModel.setSecondName(intent.getStringExtra("TENANT_SECOND_NAME"))
        viewModel.setApartmentNumber(intent.getStringExtra("TENANT_APARTMENT"))
    }
}