package com.example.restaurante.model

data class ItemPedido(
    val plato: Plato,
    var cantidad: Int = 0
) {
    fun subtotal(): Int = cantidad * plato.precio
}
