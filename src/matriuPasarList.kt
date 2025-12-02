import java.util.Scanner

fun main() {
    val scan: Scanner = Scanner(System.`in`)

    var numAlumnos: Int = 0
    var continuar: Boolean = true

    //Entrada del numero de alumnos
    do {
        println("Cuanto alumnos hay e la clase ?")
        if (scan.hasNextInt()) {
            numAlumnos = scan.nextInt()
            continuar = true
        } else {
            println("Valor no valido, vuelva a intentarlo")
            scan.nextLine()
            continuar = false
        }
    } while (!continuar)
    val array: Array<String> = Array(numAlumnos, { alumnos() })

    //Buscar alumnos per caràcter
    buscarAlumnos(array)

}


// Funcion para hacer el control de entradas de los nombres de alumnos
fun alumnos(): String {
    var nombre: String = ""
    var continuar: Boolean = true

    println("Nombre del alumno:")
    do {
        nombre = readln().toString()
        if (nombre.isNotEmpty()) {
            continuar = true

        } else {
            println("Valor no valido, vuelva a intentarlo")
            continuar = false
        }
    } while (!continuar)
    return nombre
}

// Funcion para buscar alumnos por caracter
fun buscarAlumnos(array: Array<String>) {
    val scan: Scanner = Scanner(System.`in`)

    var char: String = ""
    var continuar: Boolean = true
    var empezaChar: Int = 0
    var conteChar: Int = 0
    var contador: Int = 0
    var nombre: String = ""

    //Entrada del char para buscar alumnos
    do {
        println("Ingrese un caracter para buscar alumnos:")
        // No encontré el hasNextChar()
        if (scan.hasNext()) {
            char = scan.next()[0].toString().lowercase()
            continuar = true
        } else {
            println("Valor no valido, vuelva a intentarlo")
            scan.nextLine()
            continuar = false
        }
    } while (!continuar)

    for (i in 0 until array.size) {
        // Nombres con el caracter
        if (array[i].lowercase().contains(char)) {
            nombre += array[i] + ", "
        }

        // Nombres que empiezan por el caracter
        if (array[i][0].lowercase().toString() == char) {
            empezaChar += 1
        }

        // Nombres que contienen el caracter
        if (array[i].lowercase().contains(char)) {
            conteChar += 1
        }

        //Catidad de caracteres que contiene todos los nombres
        if (array[i].lowercase().contains(char))
            for (j in array[i]) {
                if (j.toString().lowercase() == char) {
                    contador += 1
                }
            }
    }
    println("Nombres que empiezan por $char: " + empezaChar)
    println("Nombres que contienen $char: " + conteChar)
    println("Veces que se repite el caracter $char: " + contador)
    println("Nombres con el caracter $char: " + nombre)
}