package com.example.restaurante.model

/**
 * Representa una mesa del restaurante.
 * En este taller existe una sola mesa (Mesa 1).
 * La mesa contiene un Pedido, y puede entregar los totales.
 */
class Mesa(val numero: Int = 1) {

    val pedido: Pedido = Pedido()

    fun totalSinPropina(): Int = pedido.totalSinPropina()

    fun propina(aplicar: Boolean): Int = pedido.montoPropina(aplicar)

    fun totalFinal(aplicar: Boolean): Int = pedido.totalFinal(aplicar)
}
