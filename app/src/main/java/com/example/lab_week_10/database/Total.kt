package com.example.lab_week_10.database // Ganti ini jika perlu

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "total")
data class Total(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Long = 0, // Tutorial menggunakan autoGenerate, tapi logikanya mengandalkan ID=1, jadi kita hapus autoGenerate

    @ColumnInfo(name = "total")
    val total: Int = 0,
)