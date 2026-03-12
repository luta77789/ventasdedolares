package com.example.billetera

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DollarTransactionDao {

    @Insert
    suspend fun insert(transaction: DollarTransaction)

    @Query("SELECT * FROM dollar_transactions ORDER BY timestamp DESC")
    suspend fun getAllTransactions(): List<DollarTransaction>
}