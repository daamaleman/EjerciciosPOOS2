data class Pedido(val cliente: String, val platillo: String, val precio: Double)

fun main() {
    println("=== TOMA DE PEDIDOS - FRITANGA ===")
    print("Nombre del cliente: ")
    val cliente = readln()

    print("Platillo a ordenar: ")
    val platillo = readln()

    print("Precio total (C$): ")
    val precio = readln().toDouble()

    val miPedido = Pedido(cliente, platillo, precio)
    println("\n✅ Orden confirmada: $miPedido")
}