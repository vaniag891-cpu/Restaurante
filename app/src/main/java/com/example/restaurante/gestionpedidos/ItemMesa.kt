package com.example.restaurante.gestionpedidos

//clase que representa los platos solicitados por una mesa
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
){
    //funcion que calcula el subtotal del plato solicitado
    fun calcularSubtotal(): Int{

        // multiplica el precio unitario por la cantidad solicitada
         return itemMenu.precio * cantidad
    }
}

