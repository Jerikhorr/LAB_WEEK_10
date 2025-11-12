package com.example.lab_week_10 // Ganti ini jika perlu

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room // <-- IMPORT BARU
import com.example.lab_week_10.database.Total // <-- IMPORT BARU
import com.example.lab_week_10.database.TotalDatabase // <-- IMPORT BARU
import com.example.lab_week_10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {

    // (Langkah 11) Buat instance Database
    private val db by lazy { prepareDatabase() }

    // (Langkah 11) Buat instance ViewModel
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    // (Langkah 12) Perbarui onCreate
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi nilai dari database
        initializeValueFromDatabase()
        // Siapkan ViewModel
        prepareViewModel()
    }

    // (Langkah 15) Perbarui onPause
    override fun onPause() {
        super.onPause()

        // --- PERBAIKAN PENTING ---
        // Gunakan 'viewModel.total.value ?: 0' untuk menghindari crash
        // jika nilainya null. JANGAN GUNAKAN '!!'.
        val currentTotal = viewModel.total.value ?: 0
        db.totalDao().update(Total(ID, currentTotal))
    }

    private fun updateText(total: Int) {
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    private fun prepareViewModel() {
        viewModel.total.observe(this) { totalValue ->
            updateText(totalValue ?: 0)
        }

        findViewById<Button>(R.id.button_increment).setOnClickListener {
            viewModel.incrementTotal()
        }
    }

    // --- FUNGSI BARU (Langkah 13) ---
    private fun prepareDatabase(): TotalDatabase {
        return Room.databaseBuilder(
            applicationContext,
            TotalDatabase::class.java, "total-database"
        ).allowMainThreadQueries().build() // allowMainThreadQueries() tidak disarankan di app production
    }

    // --- FUNGSI BARU (Langkah 13) ---
    private fun initializeValueFromDatabase() {
        val totalList = db.totalDao().getTotal(ID)
        if (totalList.isEmpty()) {
            // Jika DB kosong, masukkan nilai awal
            db.totalDao().insert(Total(id = ID, total = 0))
            viewModel.setTotal(0) // Pastikan ViewModel juga 0
        } else {
            // Jika ada data, set ViewModel ke data tersebut
            viewModel.setTotal(totalList.first().total)
        }
    }

    // --- COMPANION OBJECT BARU (Langkah 13) ---
    companion object {
        const val ID: Long = 1
    }
}