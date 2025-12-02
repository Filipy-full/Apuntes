import java.util.Scanner
import kotlin.ranges.until

fun main() {
    val scan: java.util.Scanner = java.util.Scanner(java.lang.System.`in`)
    val casos = scan.nextInt()

    for (t in 0 until casos) {
        val fila = scan.nextInt()
        val columna = scan.nextInt()

        val matriu = Array(fila) { IntArray(columna) }
        val usado = Array(fila) { BooleanArray(columna) }
        var lineas: Int = 0

        for (i in 0 until fila)
            for (j in 0 until columna)
                if (scan.hasNextInt()) {
                    matriu[i][j] = scan.nextInt()
                } else {
                    return
                }

        for (i in 0 until fila) {
            var j = 0
            while (j < columna) {
                if (matriu[i][j] == 1 && !usado[i][j]) {
                    var k = j
                    var conteo: Int = 0
                    while (k < columna && matriu[i][k] == 1 && !usado[i][k]) {
                        conteo++
                        k++
                    }

                    if (conteo >= 2) {
                        lineas++
                        for (x in j until k) {
                            usado[i][x] = true
                        }
                    }
                    j = k
                } else {
                    j++
                }
            }
        }

        for (j in 0 until columna) {
            var i = 0
            while (i < fila) {
                if (matriu[i][j] == 1 && !usado[i][j]) {
                    var k = i
                    var conteo: Int = 0
                    while (k < fila && matriu[k][j] == 1 && !usado[k][j]) {
                        conteo++
                        k++
                    }

                    if (conteo >= 2) {
                        lineas++
                        for (x in i until k) {
                            usado[x][j] = true
                        }
                    }
                    i = k
                } else {
                    i++
                }
            }
        }

        kotlin.io.println(lineas)
    }
}