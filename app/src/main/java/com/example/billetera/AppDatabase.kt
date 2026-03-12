package com.example.billetera

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [DollarTransaction::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dollarTransactionDao(): DollarTransactionDao
}