data class Producto(val nombre: String, val precio: Double, val cantidad: Int)

fun main() {
    println("=== INGRESO DE PRODUCTOS - PULPERÍA ===")
    print("Nombre del producto (ej. Arroz): ")
    val nombre = readln()

    print("Precio unitario (C$): ")
    val precio = readln().toDouble()

    print("Cantidad en inventario: ")
    val cantidad = readln().toInt()

    val nuevoProducto = Producto(nombre, precio, cantidad)

    println("\n✅ Producto registrado correctamente:")
    println(nuevoProducto)
}