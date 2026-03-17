class Libro(val titulo: String, val autor: String, val anioPublicacion: Int) {
    fun mostrarInformacion() {
        println("\n📚 Libro añadido -> '$titulo' por $autor ($anioPublicacion)")
    }
}

fun main() {
    println("=== INGRESO DE NUEVO LIBRO ===")
    print("Título del libro: ")
    val titulo = readln()

    print("Autor: ")
    val autor = readln()

    print("Año de publicación (ej. 2021): ")
    val anio = readln().toInt()

    val nuevoLibro = Libro(titulo, autor, anio)
    nuevoLibro.mostrarInformacion()
}