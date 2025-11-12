package com.example.lab_week_10.viewmodels // Ganti ini jika perlu

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel : ViewModel() {

    private val _total = MutableLiveData<Int>()
    val total: LiveData<Int>
        get() = _total

    init {
        _total.value = 0
    }

    fun incrementTotal() {
        val currentTotal = _total.value ?: 0
        _total.value = currentTotal + 1
    }

    // --- TAMBAHKAN FUNGSI INI (Langkah 14) ---
    // Setel nilai total baru
    fun setTotal(newTotal: Int) {
        // Gunakan .value karena kita memanggilnya dari main thread
        // di MainActivity
        _total.value = newTotal
    }
}