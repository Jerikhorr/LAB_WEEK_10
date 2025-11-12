package com.example.lab_week_10.viewmodels // Ganti ini jika perlu

// --- TAMBAHKAN IMPORTS INI ---
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel : ViewModel() {

    // Tentukan tipe datanya sebagai <Int>
    private val _total = MutableLiveData<Int>()
    val total: LiveData<Int>
        get() = _total

    init {
        // Atur nilai awal
        _total.value = 0
    }

    fun incrementTotal() {
        // Cara aman untuk menambah nilai LiveData
        // 1. Ambil nilai saat ini, jika null anggap 0
        val currentTotal = _total.value ?: 0
        // 2. Tambah 1 dan perbarui nilainya
        _total.value = currentTotal + 1

        // Catatan: Gunakan .value jika di main thread, .postValue jika di background thread.
        // Karena klik tombol terjadi di main thread, .value lebih disarankan.
    }
}