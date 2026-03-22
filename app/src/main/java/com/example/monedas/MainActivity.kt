package com.example.monedas

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextCantidad: EditText
    private lateinit var spinnerOrigen: Spinner
    private lateinit var spinnerDestino: Spinner
    private lateinit var btnConvertir: Button
    private lateinit var tvResultado: TextView

    // Tasas referenciales respecto al SOL (PEN)
    // 1 unidad de moneda = cuántos PEN vale
    private val tasas = mapOf(
        "Nuevo Sol (PEN)" to 1.0,
        "Dólar (USD)" to 3.75,
        "Euro (EUR)" to 4.10,
        "Libra (GBP)" to 4.80,
        "Rupia (INR)" to 0.045,
        "Real (BRL)" to 0.76,
        "Peso Mexicano (MXN)" to 0.22,
        "Yuan (CNY)" to 0.52,
        "Yen (JPY)" to 0.025
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextCantidad = findViewById(R.id.editTextCantidad)
        spinnerOrigen = findViewById(R.id.spinnerOrigen)
        spinnerDestino = findViewById(R.id.spinnerDestino)
        btnConvertir = findViewById(R.id.btnConvertir)
        tvResultado = findViewById(R.id.tvResultado)

        val monedas = tasas.keys.toList()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            monedas
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerOrigen.adapter = adapter
        spinnerDestino.adapter = adapter

        btnConvertir.setOnClickListener {
            convertirMoneda()
        }
    }

    private fun convertirMoneda() {
        val textoCantidad = editTextCantidad.text.toString().trim()

        if (textoCantidad.isEmpty()) {
            Toast.makeText(this, "Ingrese una cantidad", Toast.LENGTH_SHORT).show()
            return
        }

        val cantidad = textoCantidad.toDoubleOrNull()
        if (cantidad == null || cantidad <= 0) {
            Toast.makeText(this, "Ingrese un número válido mayor a 0", Toast.LENGTH_SHORT).show()
            return
        }

        val monedaOrigen = spinnerOrigen.selectedItem.toString()
        val monedaDestino = spinnerDestino.selectedItem.toString()

        val tasaOrigen = tasas[monedaOrigen] ?: 1.0
        val tasaDestino = tasas[monedaDestino] ?: 1.0

        // Convertir primero a PEN y luego a la moneda destino
        val cantidadEnPen = cantidad * tasaOrigen
        val resultado = cantidadEnPen / tasaDestino

        tvResultado.text = "Resultado: %.2f %s".format(resultado, monedaDestino)
    }
}