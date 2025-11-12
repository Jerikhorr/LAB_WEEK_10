package com.example.lab_week_10 // Ganti ini jika perlu

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        prepareViewModel()
    }

    private fun updateText(total: Int) {
        // Ini mencari text_total di activity_main.xml
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    // --- PERBAIKI FUNGSI INI ---
    private fun prepareViewModel() {
        // Observer akan mengembalikan 'it' sebagai 'Int?' (nullable Int)
        viewModel.total.observe(this) { totalValue ->
            // Gunakan 'totalValue ?: 0' untuk menangani jika nilainya null
            // Ini akan mengirim 0 ke updateText jika totalValue adalah null
            updateText(totalValue ?: 0)
        }

        findViewById<Button>(R.id.button_increment).setOnClickListener {
            viewModel.incrementTotal()
        }
    }
}