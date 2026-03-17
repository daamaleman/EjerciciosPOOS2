class Bus(val numeroRuta: Int, val capacidad: Int, val conductor: String) {
    fun iniciarRuta() {
        println("\n🚌 La ruta #$numeroRuta conducida por $conductor ha iniciado. (Capacidad: $capacidad pasajeros)")
    }
}

fun main() {
    println("=== DESPACHO DE BUSES URBANOS ===")
    print("Número de ruta (ej. 114): ")
    val ruta = readln().toInt()

    print("Capacidad máxima de pasajeros: ")
    val capacidad = readln().toInt()

    print("Nombre del conductor asignado: ")
    val conductor = readln()

    val miBus = Bus(ruta, capacidad, conductor)
    miBus.iniciarRuta()
}