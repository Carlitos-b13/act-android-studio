fun main() {

    // Variable que no cambia
    val nombre = "Carlos"

    // Variable que sí cambia
    var edad = 21

    // Lista mutable de materias
    val materias = mutableListOf(
        "Desarrollo de Backend III",
        "Desarrollo de Apps Móviles I",
        "Desarrollo de Frontend II",
        "Programación Funcional",
        "Programación Orientada a Pruebas"
    )

    // Agregar materias
    materias.add("Patrones de Diseño")
    materias.add("Desarrollo de Frontend I")


    // Nombre y edad
    println("Hola, soy $nombre y tengo $edad años")

    // Verificar si la edad es par o impar
    if (edad % 2 == 0) {
        println("La edad es par")
    } else {
        println("La edad es impar")
    }

    // Mostrar materias
    println("Materias:")

    for (materia in materias) {
        println("- $materia")
    }

    // Capturar precio y cantidad
    print("Ingresa el precio: ")
    val precio = readLine()!!.toDouble()

    print("Ingresa la cantidad: ")
    val cantidad = readLine()!!.toInt()

    // Calcular total
    var total = precio * cantidad

    // Aplicar descuento
    if (total > 100) {

        val descuento = total * 0.33
        total -= descuento

        println("Se aplicó un descuento del 33%")
        println("Total con descuento: $total")

    } else {

        println("No se aplicó descuento")
        println("Total: $total")
    }

    // Set de hobbies
    val hobbies = setOf(
        "Videojuegos",
        "Fútbol",
        "Música",
        "Ir a correr",
        "Ver películas y series",
        "Gym"
    )

    // Mostrar hobbies
    println("Hobbies:")
    println(hobbies)

    // Mostrar cantidad de hobbies
    println("Cantidad de hobbies: ${hobbies.size}")

    // Mapa del estudiante
    val estudiante = mapOf(
        "Nombre" to "Carlos",
        "Carrera" to "Ing. Desarrollo de Software",
        "Escuela" to "Cesun"
    )

    println(estudiante)

    println("Mi nombre es: ${estudiante["Nombre"]}")

    // Mapa de países y capitales
    val paises = mapOf(
        "México" to "Ciudad de México",
        "España" to "Madrid",
        "Francia" to "París",
        "Argentina" to "Buenos Aires",
        "Japón" to "Tokio"
    )

// Seleccionar un país
    println("Escribe un país:")
    val paisSeleccionado = readLine()

    if (paises.containsKey(paisSeleccionado)) {

        println("La capital de $paisSeleccionado es ${paises[paisSeleccionado]}")

    } else {

        println("Ese país no está en la lista")
    }

// Mostrar solo los países
    println("Lista de países:")

    for (pais in paises.keys) {
        println(pais)
    }
}