/**
 * Clase Estudiante (Mantiene la misma estructura original)
 */
class Estudiante(
    val nombre: String,
    val carnet: String,
    val carrera: String,
    val anio: Int
) {
    fun mostrarDatos() {
        println("\n✅ ¡Estudiante Registrado con Éxito!")
        println("Nombre: $nombre | Carnet: $carnet | Carrera: $carrera | Año: $anio°")
        println("----------------------------------------------------\n")
    }
}

fun main() {
    println("=== SISTEMA DE INGRESO DE ESTUDIANTES ===")

    // 1. Pedir el nombre
    print("Por favor, ingresa el nombre del estudiante: ")
    val nombreIngresado = readln()

    // 2. Pedir el carnet
    print("Ingresa el número de carnet: ")
    val carnetIngresado = readln()

    // 3. Pedir la carrera
    print("Ingresa la carrera que estudia: ")
    val carreraIngresada = readln()

    // 4. Pedir el año y convertir el texto a número entero (Int)
    print("Ingresa el año que cursa (solo el número, ej: 2): ")
    val anioIngresado = readln().toInt()

    // 5. Crear el objeto con los datos que el usuario acaba de escribir
    val nuevoEstudiante = Estudiante(
        nombre = nombreIngresado,
        carnet = carnetIngresado,
        carrera = carreraIngresada,
        anio = anioIngresado
    )

    // 6. Mostrar los datos
    nuevoEstudiante.mostrarDatos()
}