package com.example.lab_week_10.database // Ganti ini jika perlu

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Total::class], version = 1)
abstract class TotalDatabase : RoomDatabase() {

    abstract fun totalDao(): TotalDao
    // Kita tidak perlu companion object 'instance' di sini
    // karena Activity akan menanganinya
}