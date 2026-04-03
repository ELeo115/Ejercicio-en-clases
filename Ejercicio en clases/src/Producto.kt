class Producto(
    val nombre: String,
    val precio: Double,
    var cantidad: Int,
    val cantidadMinima: Int
) {
    fun estaEnStockCritico(): Boolean {
        return cantidad <= cantidadMinima
    }
    fun calcularValorTotal(): Double {
        return precio * cantidad
    }
    fun abastecer(unidades: Int) {
        if (unidades > 0) {
            cantidad += unidades
            println("Se abastecieron $unidades unidades de $nombre. Stock actual: $cantidad")
        } else {
            println("La cantidad a abastecer debe ser mayor que 0.")
        }
    }
    fun vender(unidades: Int): Boolean {
        return if (unidades > 0 && cantidad >= unidades) {
            cantidad -= unidades
            println("Se vendieron $unidades unidades de $nombre. Stock actual: $cantidad")
            true
        } else {
            println("No se pudo vender $unidades unidades de $nombre. Stock insuficiente.")
            false
        }
    }
}