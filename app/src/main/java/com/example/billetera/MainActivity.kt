package com.example.billetera

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var transactionDao: DollarTransactionDao

    private lateinit var amountEditText: EditText
    private lateinit var buyButton: Button
    private lateinit var sellButton: Button
    private lateinit var historyTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        amountEditText = findViewById(R.id.amountEditText)
        buyButton = findViewById(R.id.buyButton)
        sellButton = findViewById(R.id.sellButton)
        historyTextView = findViewById(R.id.historyTextView)

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "dollar_database"
        ).build()

        transactionDao = db.dollarTransactionDao()

        buyButton.setOnClickListener {
            guardarTransaccion("Compra")
        }

        sellButton.setOnClickListener {
            guardarTransaccion("Venta")
        }

        cargarHistorial()
    }

    private fun guardarTransaccion(tipo: String) {
        val textoMonto = amountEditText.text.toString().trim()

        if (textoMonto.isEmpty()) {
            Toast.makeText(this, "Ingrese un monto", Toast.LENGTH_SHORT).show()
            return
        }

        val monto = textoMonto.toDoubleOrNull()

        if (monto == null || monto <= 0) {
            Toast.makeText(this, "Ingrese un monto válido", Toast.LENGTH_SHORT).show()
            return
        }

        val transaction = DollarTransaction(
            type = tipo,
            amount = monto,
            timestamp = System.currentTimeMillis()
        )

        lifecycleScope.launch {
            transactionDao.insert(transaction)
            amountEditText.text.clear()
            Toast.makeText(
                this@MainActivity,
                "$tipo registrada correctamente",
                Toast.LENGTH_SHORT
            ).show()
            cargarHistorial()
        }
    }

    private fun cargarHistorial() {
        lifecycleScope.launch {
            val lista = transactionDao.getAllTransactions()

            if (lista.isEmpty()) {
                historyTextView.text = "No hay transacciones registradas"
            } else {
                val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

                val texto = buildString {
                    append("Historial de transacciones:\n\n")
                    for (item in lista) {
                        append("ID: ${item.id}\n")
                        append("Tipo: ${item.type}\n")
                        append("Monto: ${item.amount}\n")
                        append("Fecha: ${formato.format(Date(item.timestamp))}\n")
                        append("-------------------------\n")
                    }
                }

                historyTextView.text = texto
            }
        }
    }
}