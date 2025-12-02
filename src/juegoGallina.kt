import java.util.Scanner

fun main() {
    val scan: Scanner = Scanner(System.`in`)
    var continuar = false
    var opcionUser: Int = 0
    var cantidad: Int = 0
    var DoubleTotal: Double = 0.0

    val gallina = 6
    val patata = 2
    val kiloMedioPatatas = 1.5
    val cabra = 5
    val huevos = 3.0
    val docenaHuevo = 12.0
    val caballo = 12
    var total = 0

    println(
        """
        Bienvenido al mercado de intercambio de productos (Selecciona una opción ente 0..5)
            Aqui tenemos los seguintes productos (Selleciona uno):
                1: Gallina
                2: 1,5kg de patatas
                3: Cabra
                4: 12 huevos
                5: Caballo
                0: Salir
    """.trimIndent()
    )
    do {
        if (scan.hasNextInt()) {
            opcionUser = scan.nextInt()
            if (opcionUser in 0..5) {
                continuar = true
            } else {
                continuar
            }

        } else {
            continuar
        }
    } while (!continuar)

    println("Inserte la cantidad")


    do {
        do {
            if (scan.hasNextInt()) {
                cantidad = scan.nextInt()
                if (cantidad in 0..5) {
                    continuar = true
                } else {
                    continuar
                }

            } else {
                continuar
            }
        } while (!continuar)

        when (opcionUser) {
            0 -> {
                println("Saliendo!")
                continuar
            }

            1 -> {
                total = gallina * cantidad
                println("Total: $total")

            }

            2 -> {
                if (cantidad >= 1.5) {
                    DoubleTotal = (cantidad / kiloMedioPatatas) * patata
                    println("Total: ${"%.0f".format(DoubleTotal)}")
                }else{
                    println("Como minimo debe comprar 1,5kg")
                }

            }

            3 -> {
                total = cabra * cantidad
                println("Total: $total")
            }

            4 -> {
                if (cantidad >= 12) {
                    DoubleTotal = (docenaHuevo % cantidad) * huevos
                    println("Total: $DoubleTotal")
                }else println("Debe seleccionar mas de 12 huevos")
            }

            5 -> {
                total = caballo * cantidad
                println("Total: $total")
            }
        }
    }while (opcionUser == 0)

}
