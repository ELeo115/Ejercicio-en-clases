class Inventario {
    private val productos = mutableListOf<Producto>()
    fun agregarProducto(producto: Producto) {
        productos.add(producto)
        println("Producto agregado: ${producto.nombre}")
    }
    fun productosEnAlerta(): List<Producto> {
        return productos.filter { it.estaEnStockCritico() }
    }
    fun valorTotalInventario(): Double {
        return productos.sumOf { it.calcularValorTotal() }
    }
    fun reportar() {
        println("\n================= REPORTE DE INVENTARIO ===============")
        for (producto in productos) {
            println("Producto: ${producto.nombre}")
            println("Precio: Q${producto.precio}")
            println("Cantidad: ${producto.cantidad}")
            println("Cantidad mínima: ${producto.cantidadMinima}")
            println("Valor total: Q${producto.calcularValorTotal()}")
            println("¿Stock crítico?: ${if (producto.estaEnStockCritico()) "Sí" else "No"}")
            println("--------------------------------------------------------------")
        }
        println("Valor total del inventario: Q${valorTotalInventario()}")
        val alerta = productosEnAlerta()
        if (alerta.isNotEmpty()) {
            println("\nProductos en alerta de stock:")
            for (producto in alerta) {
                println("- ${producto.nombre} (Cantidad: ${producto.cantidad})")
            }
        } else {
            println("\nNo hay productos en alerta de stock.")
        }
        println("=================================================================")
    }
}