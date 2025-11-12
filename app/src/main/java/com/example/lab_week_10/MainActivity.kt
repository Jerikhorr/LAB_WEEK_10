// Lokasi: app/src/main/java/com/example/namaappanda/MainActivity.kt
package com.example.lab_week_10 // Ganti ini jika perlu

// --- TAMBAHKAN SEMUA IMPORTS INI ---
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_10.viewmodels.TotalViewModel // Pastikan ini menunjuk ke ViewModel Anda
// --- AKHIR DARI IMPORTS ---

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
        // Gunakan <TextView> agar Kotlin tahu ini TextView
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    private fun prepareViewModel() {
        // Sekarang .observe() akan BERFUNGSI karena viewModel.total adalah LiveData
        viewModel.total.observe(this) { total ->
            updateText(total)
        }

        // Gunakan <Button> agar Kotlin tahu ini Button
        findViewById<Button>(R.id.button_increment).setOnClickListener {
            viewModel.incrementTotal()
        }
    }
}