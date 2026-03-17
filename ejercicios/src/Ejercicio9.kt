open class Persona(val nombre: String, val edad: Int)

class Estudiante(nombre: String, edad: Int, val promedio: Double) : Persona(nombre, edad) {
    fun mostrar() = println("\n📖 Estudiante: $nombre | Edad: $edad | Promedio: $promedio")
}

fun main() {
    println("=== MATRÍCULA DE ESTUDIANTE ===")
    print("Nombre del alumno: ")
    val nombre = readln()

    print("Edad: ")
    val edad = readln().toInt()

    print("Promedio de notas (ej. 85.5): ")
    val promedio = readln().toDouble()

    val alumno = Estudiante(nombre, edad, promedio)
    alumno.mostrar()
}