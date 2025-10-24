package com.example.maddlab2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.maddlab2.databinding.ActivityBillCalculatorBinding
import java.text.NumberFormat
import java.util.Locale

class BillCalculatorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBillCalculatorBinding

    // Lab-provided constants
    private val fixedCharge = 150.0          // LKR
    private val unitCost = 29.0              // LKR per unit
    private val vatRate = 0.15               // 15%

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBillCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {
            val unitsText = binding.etUnits.text?.toString()?.trim().orEmpty()
            if (unitsText.isEmpty()) {
                Toast.makeText(this, "Please enter units", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val units = unitsText.toDoubleOrNull()
            if (units == null || units < 0) {
                Toast.makeText(this, "Units must be a non-negative number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val subtotal = fixedCharge + (units * unitCost)
            val totalWithVat = subtotal * (1 + vatRate)

            // Format in LKR
            val currency = NumberFormat.getCurrencyInstance(Locale("en", "LK"))
            binding.tvBillValue.text = currency.format(totalWithVat)
        }
    }
}
