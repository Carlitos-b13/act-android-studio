fun main() {

    // Variable que no cambia
    val nombre = "Carlos"

    // Variable que sí cambia
    var edad = 21

    // Lista de materias
    val materias = listOf(
        "Desarrollo de Backend III",
        "Desarrollo de Apps Móviles I",
        "Desarrollo de Frontend II",
        "Programación Funcional",
        "Programación Orientada a Pruebas"
    )

    // Nombre y edad
    println("Hola, soy $nombre y tengo $edad años")

    // Verificar si la edad es par o impar
    if (edad % 2 == 0) {
        println("La edad es par")
    } else {
        println("La edad es impar")
    }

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
}

