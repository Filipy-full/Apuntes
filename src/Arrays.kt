import java.util.*
import kotlin.random.Random

//Crear una secuencia de 1000 registro de frecuencia cardiaca entre 60 y 200
fun main() {
    val scan: Scanner = Scanner(System.`in`)


    //Contadores
    var fEnIntervalo: Int = 0
    var fSobreIntervalo: Int = 0
    var fBajoIntervalo: Int = 0

    //Validador de entrada
    var valido: Boolean = true

    //Crear IntArray i Random.nextInt
    val array: IntArray = IntArray(1000)
    val frecuenciaRandom: Int = Random.nextInt(60, 200)

    //Valores del user
    var num = 0
    var num2 = 0




    //Poner las frecuencias random con valor diferente dentro del array y mostrarlo
    for (i in 0..999
    ) {
        for (y in 0..i) {
            if (array[y] == frecuenciaRandom) {
                array[y] = Random.nextInt(60, 200)
            }
        }
        array[i] = frecuenciaRandom
    }
    println("Valores del array: ${array.joinToString(", ")}")

    /*Calcular media de frecuencias con la función average
    val media = array.average()
    println("Media de frecuencias: $media")
    */

    //Variables para calcular la media de frecuencias, podría haber utilizado el anterior método comentado.
    val sumFrecuencias: Int = array.sum() //Utilizo la función sum, pero podría utilizar un contador dentro de bucle "for()"
    val mediaFrecuencias = ("%.2f").format(sumFrecuencias.toDouble() / 1000)


    do {
        println("Ingrese dos frecuencias entre 60 y 200: ")


        do {
            print("Valor mínimo: ")
            if (scan.hasNextInt()) {
                num = scan.nextInt()
                valido = true
            } else {
                println("Entrada inválida. Intente nuevamente.")
                valido = false
                scan.nextLine() // limpiar
            }
        }while (!valido)


    do {
        print("Valor máximo: ")
        if (scan.hasNextInt()) {
            num2 = scan.nextInt()
            valido = true
        } else {
            println("Entrada inválida. Intente nuevamente.")
            valido = false
            scan.nextLine() // limpiar
        }
    }while (!valido)

        if (num in 60..200 && num2 in 60..200 && num < num2) {
            valido = true
        } else {
            println("Los valores deben estar entre 60 y 200 y el mínimo debe ser menor que el máximo.")
            valido = false
        }


    } while (!valido)


    //Bucle for para encontrar los valores dentro del rango, bajo y sobre.
    for (i in array){
        if(i in (num + 1)..<num2){
            fEnIntervalo ++
            // println("Dentro del rango: $fEnIntervalo")


        } else if(i < num){
            fBajoIntervalo ++
            // println("Bajo el minimo: $fBajoIntervalo")
        } else{
            fSobreIntervalo ++
            // println("Sobre el maximo: $fSobreIntervalo")


        }
    }


    //Variables para calcular las veces en porcentaje
    val porcEnIntervalo = (fEnIntervalo.toDouble() / 100) * 10
    val porcBajoIntervalo = (fBajoIntervalo.toDouble() / 100) * 10
    val porcSobreIntervalo = (fSobreIntervalo.toDouble() / 100) * 10
    val total = fEnIntervalo + fBajoIntervalo + fSobreIntervalo

    //Presentación de resultados
    println("\nTotal de frecuencia: $total veces (${"%.2f".format((total * 10.0 / 100))}%)")
    println("Media de frecuencia: ${mediaFrecuencias} BPM\n") //Utilizo \n para crear espacio entre línea en lugar de un print vacío.

    println("Dentro del intervalo: $fEnIntervalo veces (${("%.2f").format(porcEnIntervalo)}%)")
    println("Por debajo del intervalo: $fBajoIntervalo veces (${("%.2f").format(porcBajoIntervalo)}%)")
    println("Por encima del intervalo: $fSobreIntervalo veces (${("%.2f").format(porcSobreIntervalo)}%)")




}







