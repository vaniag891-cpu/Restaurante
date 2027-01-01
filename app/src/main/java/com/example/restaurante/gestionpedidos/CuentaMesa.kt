package com.example.restaurante.gestionpedidos

//clase que administra los pedidos
class CuentaMesa(

    //numero que identifica la mesa del restaurante
    val numeroMesa: Int
) {
    //lista mutable que almacena los platos solicitados
    private val pedidos = mutableListOf<ItemMesa>()

    //funcion que sirve para agregar un nuevo pedido a la lista
    fun agregarPedido(pedido: ItemMesa){
        pedidos.add(pedido)
    }

    //funcion que calcula el total de la cuenta sin propina
    fun calcularTotalSinPropina(): Int{
        return pedidos.sumOf { it.calcularSubtotal() }
    }

    //funcion que calcula el 10% de propina sobre el total de la cuenta
    fun calcularPropina(): Int{
        return calcularTotalSinPropina() * 10/100
    }

    //funcion que calcula el total final de la cuenta
    fun calcularTotalConPropina(incluirPropina: Boolean): Int{

        //si incluirPropina es true,suma la propina al total
        return if (incluirPropina){
            calcularTotalSinPropina() + calcularPropina()
        }
        else{
            calcularTotalSinPropina()
        }
    }
}