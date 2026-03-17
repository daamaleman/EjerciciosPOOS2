open class Empleado(val nombre: String, val salario: Double)

class Programador(nombre: String, salario: Double, val lenguaje: String) : Empleado(nombre, salario) {
    fun mostrarInfo() {
        println("\n💻 Programador Registrado -> Nombre: $nombre | Salario: $$salario | Lenguaje: $lenguaje")
    }
}

fun main() {
    println("=== CONTRATACIÓN DE PROGRAMADOR ===")
    print("Nombre del desarrollador: ")
    val nombre = readln()

    print("Salario acordado ($): ")
    val salario = readln().toDouble()

    print("Lenguaje principal (ej. Kotlin): ")
    val lenguaje = readln()

    val dev = Programador(nombre, salario, lenguaje)
    dev.mostrarInfo()
}