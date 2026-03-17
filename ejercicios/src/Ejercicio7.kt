interface Vehiculo { fun mover() }

class Camion(val carga: String) : Vehiculo {
    override fun mover() = println("\n🚛 Camión moviendo carga de: $carga")
}

fun main() {
    println("=== DESPACHO DE CARGA PESADA ===")
    print("¿Qué tipo de carga llevará el camión hoy?: ")
    val cargaIngresada = readln()

    val transporte = Camion(cargaIngresada)
    transporte.mover()
}