import java.util.*

/**
 * Exercises con Arrays y Strings II
 * Exercise especifico (10)
 * Extras: Crié un menu con algunos controles de error para practicar y adcioné diferentes métodos para comparar
 * las secuencia de carácter.
 * @author Filipy Rodrigues
 */
fun controlDeError(repetir1: Boolean): Boolean {
    val scan = Scanner(System.`in`)
    var respuesta: String
    do {
        print("¿Desea comparar otras secuencias? (s/n): ")
        respuesta = scan.nextLine().lowercase()

        if (respuesta != "s" && respuesta != "n") {
            println("Entrada no válida. Por favor, escriba 's' o 'n'.")
        }
    } while (respuesta != "s" && respuesta != "n")

    return respuesta == "s"
}

fun main() {
    val scan = Scanner(System.`in`)
    var opcion: Int = 0
    var valido: Boolean
    var repetir: Boolean = true


    //Bucle principal
    do {
        // Menu principal
        println(
            """
    ╔══════════════════════════════════════════╗
    ║                                          ║
    ║           MENÚ DE COMPARACIÓN            ║
    ║                                          ║
    ╠══════════════════════════════════════════╣
    ║  0.  Salir                               ║
    ║  1.  Comparar con contentEquals()        ║
    ║  2.   Comparar con "=="                  ║
    ║  3.  Comparar con array + for            ║
    ╚══════════════════════════════════════════╝
    """.trimIndent()
        )

        do {
            print("Seleccione una opción: ")

            if (scan.hasNextInt()) {
                opcion = scan.nextInt()
                scan.nextLine()
                valido = true
            } else {
                println("Valor no válido. Intente nuevamente.")
                scan.nextLine() // limpiar entrada incorrecta
                valido = false
            }
        } while (!valido)



        when (opcion) {
            0 -> println("Hasta luego!")

            1 -> {
                do {
                    println("Ingrese la primera secuencia:")
                    val cadena1 = scan.nextLine()
                    println("Ingrese la segunda secuencia:")
                    val cadena2 = scan.nextLine()

                    // Convertimos ambas cadenas a minúsculas antes de comparar
                    if (cadena1.lowercase().contentEquals(cadena2.lowercase())) {
                        println("Son iguales")
                    } else {
                        println("No son iguales")
                    }

                    repetir = controlDeError(repetir)

                } while (repetir)
            }

            2 -> {
                do {
                    println("Ingrese la primera secuencia:")
                    val cadena1 = scan.nextLine()
                    println("Ingrese la segunda secuencia:")
                    val cadena2 = scan.nextLine()

                    // Comparación sin distinguir mayúsculas/minúsculas
                    if (cadena1.equals(cadena2, ignoreCase = true)) {
                        println("Son iguales")
                    } else {
                        println("No son iguales")
                    }

                    repetir = controlDeError(repetir)
                } while (repetir)
            }

            3 -> {
                do {
                    println("Ingrese la primera secuencia:")
                    val cadena1 = scan.nextLine()
                    println("Ingrese la segunda secuencia:")
                    val cadena2 = scan.nextLine()

                    // Comparamos ignorando mayúsculas/minúsculas
                    if (cadena1.length != cadena2.length) {
                        println("No son iguales (longitudes diferentes)")
                    } else {
                        var iguales = true
                        var i = 0
                        do {
                            if (cadena1[i].lowercaseChar() != cadena2[i].lowercaseChar()) {
                                iguales = false
                            }
                            i++
                        } while (i < cadena1.length && iguales)

                        if (iguales) {
                            println("Son iguales")
                        } else {
                            println("No son iguales")
                        }
                    }
                    repetir = controlDeError(repetir)

                } while (repetir)
            }

            else -> println("Opción no válida. Intente nuevamente.")
        }

    } while (opcion != 0)
}
