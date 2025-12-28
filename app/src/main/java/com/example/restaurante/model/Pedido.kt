package com.example.restaurante.model

import kotlin.math.roundToInt
class Pedido {

    // Colección requerida: lista del menú
    private val menu: List<Plato> = listOf(
        Plato("Pastel de Choclo", 12000),
        Plato("Cazuela", 10000)
    )

    var cantidadPastel: Int = 0
    var cantidadCazuela: Int = 0

    private fun precioPastel(): Int = menu[0].precio
    private fun precioCazuela(): Int = menu[1].precio

    fun subtotalPastel(): Int = cantidadPastel * precioPastel()
    fun subtotalCazuela(): Int = cantidadCazuela * precioCazuela()

    fun totalSinPropina(): Int = subtotalPastel() + subtotalCazuela()


    fun montoPropina(aplicarPropina: Boolean): Int {
        if (!aplicarPropina) return 0
        return (totalSinPropina() * 0.10).roundToInt()
    }

    fun totalFinal(aplicarPropina: Boolean): Int =
        totalSinPropina() + montoPropina(aplicarPropina)
}
