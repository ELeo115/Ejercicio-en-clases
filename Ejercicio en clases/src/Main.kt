fun main() {
    val producto1 = Producto("Laptop", 4500.0, 10, 3)
    val producto2 = Producto("Mouse", 75.0, 5, 2)
    val producto3 = Producto("Teclado", 150.0, 2, 2)

    val inventario = Inventario()

    inventario.agregarProducto(producto1)
    inventario.agregarProducto(producto2)
    inventario.agregarProducto(producto3)

    println("\n------------ MOVIMIENTOS ------------")
    producto1.vender(4)
    producto2.vender(3)
    producto3.abastecer(5)
    producto2.vender(3)
    producto1.abastecer(2)

    inventario.reportar()
}