package com.example.restaurante

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurante.model.Mesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Mesa única del restaurante
    private val mesa = Mesa(1)

    private lateinit var etPastelCantidad: EditText
    private lateinit var etCazuelaCantidad: EditText
    private lateinit var swPropina: Switch

    private lateinit var tvPastelMonto: TextView
    private lateinit var tvCazuelaMonto: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var tvTotalPropina: TextView
    private lateinit var tvTotalFinal: TextView

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        configurarEventos()
        actualizarMontos()
    }

    private fun bindViews() {
        etPastelCantidad = findViewById(R.id.etPastelCantidad)
        etCazuelaCantidad = findViewById(R.id.etCazuelaCantidad)
        swPropina = findViewById(R.id.swPropina)

        tvPastelMonto = findViewById(R.id.tvPastelMonto)
        tvCazuelaMonto = findViewById(R.id.tvCazuelaMonto)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        tvTotalPropina = findViewById(R.id.tvTotalPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
    }

    private fun configurarEventos() {

        etPastelCantidad.addTextChangedListener(crearTextWatcher { cantidad ->
            mesa.pedido.cantidadPastel = cantidad
            actualizarMontos()
        })

        etCazuelaCantidad.addTextChangedListener(crearTextWatcher { cantidad ->
            mesa.pedido.cantidadCazuela = cantidad
            actualizarMontos()
        })

        swPropina.setOnCheckedChangeListener { _, _ ->
            actualizarMontos()
        }
    }

    private fun crearTextWatcher(onCambio: (Int) -> Unit): TextWatcher {
        return object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s?.toString()?.trim()?.toIntOrNull() ?: 0
                onCambio(cantidad.coerceAtLeast(0))
            }
        }
    }

    private fun actualizarMontos() {
        val aplicaPropina = swPropina.isChecked

        val subtotalPastel = mesa.pedido.subtotalPastel()
        val subtotalCazuela = mesa.pedido.subtotalCazuela()

        val totalSinPropina = mesa.totalSinPropina()
        val montoPropina = mesa.propina(aplicaPropina)
        val totalFinal = mesa.totalFinal(aplicaPropina)

        tvPastelMonto.text = formatoCLP.format(subtotalPastel)
        tvCazuelaMonto.text = formatoCLP.format(subtotalCazuela)
        tvTotalComida.text = formatoCLP.format(totalSinPropina)
        tvTotalPropina.text = formatoCLP.format(montoPropina)
        tvTotalFinal.text = formatoCLP.format(totalFinal)
    }
}
