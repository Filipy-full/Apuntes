import java.util.Scanner

fun controlesDeEntrada() {
    val scanner = Scanner(System.`in`)
    var valido: Boolean

    // ---------------------------
    // 1. Entrada con Scanner (Int)
    // ---------------------------
    var numero: Int = 1
    valido = false
    do {
        print("Ingresa un número entero (Scanner): ")
        if (scanner.hasNextInt()) {
            numero = scanner.nextInt()
            println("Número ingresado: $numero")
            valido = true
        } else {
            println("Entrada inválida, ingresa un entero.")
            scanner.next() // limpia entrada
        }
    } while (!valido)


    // ------------------------------
    // 2. Entrada con readln() String
    // ------------------------------
    var texto: String
    valido = false
    do {
        print("Ingresa un texto (readln): ")
        texto = readln()
        if (texto.isNotBlank()) {
            println("Texto ingresado: $texto")
            valido = true
        } else {
            println("No puede estar vacío.")
        }
    } while (!valido)


    // -----------------------------
    // 3. Entrada readln() convertida a Int
    // -----------------------------
    var edad: Int
    valido = false
    do {
        print("Ingresa tu edad (readln -> Int): ")
        val entrada = readln()
        edad = entrada.toIntOrNull() ?: -1

        if (edad >= 0) {
            println("Edad válida: $edad")
            valido = true
        } else {
            println("Edad inválida, escribe un número.")
        }
    } while (!valido)


    // -----------------------------------------
    // 4. Entrada de un Char con readln()
    // -----------------------------------------
    var letra: Char = ' '
    valido = false
    do {
        print("Ingresa una letra (char): ")
        val entrada = readln()

        if (entrada.length == 1 && entrada[0].isLetter()) {
            letra = entrada[0]
            println("Letra ingresada: $letra")
            valido = true
        } else {
            println("Debes ingresar solo una letra.")
        }
    } while (!valido)


    println("\n--- Resumen ---")
    println("Número (Scanner): $numero")
    println("Texto (String): $texto")
    println("Edad (Int): $edad")
    println("Letra (Char): $letra")
}

fun main() {
    controlesDeEntrada()
}
