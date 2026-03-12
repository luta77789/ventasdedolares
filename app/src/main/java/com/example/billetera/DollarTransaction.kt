package com.example.billetera

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dollar_transactions")
data class DollarTransaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,
    val amount: Double,
    val timestamp: Long
)