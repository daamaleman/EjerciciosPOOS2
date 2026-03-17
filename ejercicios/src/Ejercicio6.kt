class Taxi(val placa: String, val conductor: String, val modelo: String) {
    fun iniciarServicio() {
        println("\n🚖 Taxi $placa ($modelo) en servicio. Conductor: $conductor")
    }
}

fun main() {
    println("=== REGISTRO DE TURNO - COOPERATIVA DE TAXIS ===")
    print("Número de placa (ej. GR-1024): ")
    val placa = readln()

    print("Nombre del conductor: ")
    val conductor = readln()

    print("Modelo del vehículo: ")
    val modelo = readln()

    val miTaxi = Taxi(placa, conductor, modelo)
    miTaxi.iniciarServicio()
}