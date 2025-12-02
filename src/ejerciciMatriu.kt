fun main() {
    menuPrincipal()
}

fun crearMatriu(): Array<Array<String>> {

    // 18 consoles × 5 camps cadascuna
    val d: Array<Array<String>> = Array(18) { Array(5) { "" } }

    d[0]  = arrayOf("NES", "1983", "Cartutx", "Va revitalitzar la indústria; grans sagues com Mario i Zelda.", "Sobremesa")
    d[1]  = arrayOf("Super Nintendo", "1990", "Cartutx", "Gràfics i so avançats per l’època.", "Sobremesa")
    d[2]  = arrayOf("Nintendo 64", "1996", "Cartutx", "Entrada al 3D; stick analògic pioner.", "Sobremesa")
    d[3]  = arrayOf("GameCube", "2001", "Mini-disc òptic", "Potència notable; comandament icònic.", "Sobremesa")
    d[4]  = arrayOf("Wii", "2006", "Disc òptic", "Controls de moviment; èxit mundial.", "Sobremesa")
    d[5]  = arrayOf("Wii U", "2012", "Disc òptic", "Primera Nintendo en HD; GamePad amb pantalla.", "Sobremesa")
    d[6]  = arrayOf("Nintendo Switch", "2017", "Cartutx + digital", "Híbrida portàtil/sobremesa; Joy-Con.", "Híbrida")
    d[7]  = arrayOf("Game & Watch", "1980", "Jocs integrats", "Primer portàtil de Nintendo; joc únic.", "Portàtil")
    d[8]  = arrayOf("Game Boy", "1989", "Cartutx", "Tetris el va convertir en fenomen mundial.", "Portàtil")
    d[9]  = arrayOf("Game Boy Color", "1998", "Cartutx", "Compatible amb Game Boy i en color.", "Portàtil")
    d[10] = arrayOf("Game Boy Advance", "2001", "Cartutx", "Gràfics 32-bit; retrocompatibilitat.", "Portàtil")
    d[11] = arrayOf("Nintendo DS", "2004", "Cartutx", "Doble pantalla; èxit colossal.", "Portàtil")
    d[12] = arrayOf("Nintendo DS Lite", "2006", "Cartutx", "Versió més lleugera i estilitzada.", "Portàtil")
    d[13] = arrayOf("Nintendo DSi / XL", "2008", "Cartutx + digital", "Millores en càmera i memòria.", "Portàtil")
    d[14] = arrayOf("Nintendo 3DS", "2011", "Cartutx", "3D sense ulleres i retrocompatible.", "Portàtil")
    d[15] = arrayOf("New Nintendo 3DS", "2014", "Cartutx", "Més velocitat i stick extra.", "Portàtil")
    d[16] = arrayOf("Nintendo 2DS", "2013", "Cartutx", "Mateix catàleg que 3DS, sense 3D.", "Portàtil")
    d[17] = arrayOf("New 2DS XL", "2017", "Cartutx", "Última iteració; lleugera i completa.", "Portàtil")

    return d
}

fun menuPrincipal() {
    val dades = crearMatriu()
    var sortir = false

    do {
        println("\n========== FRIKIPLANET ==========")
        println("a. Mostrar tota la informació")
        println("b. Mostrar només els noms")
        println("c. Mostrar noms + anys")
        println("d. Mostrar noms + suport")
        println("e. Filtrar per tipus")
        println("f. Consoles a partir d’un any")
        println("g. Cercar paraula a característiques")
        println("h. Cercar per rang d’anys")
        println("s. Sortir")
        print("Escull una opció: ")

        val opcio = llegirChar()

        when (opcio) {
            'a' -> mostrarTaula(dades)
            'b' -> mostrarNoms(dades)
            'c' -> mostrarNomsAnys(dades)
            'd' -> mostrarNomsSuport(dades)
            'e' -> filtreTipus(dades)
            'f' -> filtrePerAny(dades)
            'g' -> cercarParaula(dades)
            'h' -> cercarRangAnys(dades)
            's' -> sortir = true
            else -> println("Opció no vàlida.")
        }

    } while (!sortir)
}


fun mostrarTaula(d: Array<Array<String>>) {
    println("\n--- TOTA LA INFORMACIÓ ---")
    for (i in d.indices) {
        println("${d[i][0]} | ${d[i][1]} | ${d[i][2]} | ${d[i][3]} | ${d[i][4]}")
    }
}

fun mostrarNoms(d: Array<Array<String>>) {
    println("\n--- NOMS ---")
    for (i in d.indices) {
        println(d[i][0])
    }
}

fun mostrarNomsAnys(d: Array<Array<String>>) {
    println("\n--- NOMS I ANYS ---")
    for (i in d.indices) {
        println("${d[i][0]} → ${d[i][1]}")
    }
}

fun mostrarNomsSuport(d: Array<Array<String>>) {
    println("\n--- NOMS I SUPORT ---")
    for (i in d.indices) {
        println("${d[i][0]} → ${d[i][2]}")
    }
}

fun filtreTipus(d: Array<Array<String>>) {
    var tipus = ""
    var valid = false

    do {
        print("Vols portàtils o sobretaula? (p/s): ")
        val entrada = readln()

        if (entrada == "p") {
            tipus = "Portàtil"
            valid = true
        } else if (entrada == "s") {
            tipus = "Sobremesa"
            valid = true
        } else {
            println("Opció incorrecta.")
        }
    } while (!valid)

    println("\n--- Consoles tipus $tipus ---")
    for (i in d.indices) {
        if (d[i][4] == tipus) {
            println("${d[i][0]} (${d[i][1]})")
        }
    }
}

fun filtrePerAny(d: Array<Array<String>>) {
    println("\nMostrar consoles a partir de quin any?")
    val any = llegirInt()

    println("\n--- Consoles des de $any ---")
    for (i in d.indices) {
        val anyConsola = d[i][1].toInt()
        if (anyConsola >= any) {
            println("${d[i][0]} → $anyConsola")
        }
    }
}

fun cercarParaula(d: Array<Array<String>>) {
    print("Paraula a cercar a les característiques: ")
    val paraula = readln().lowercase()

    println("\n--- Coincidències ---")
    for (i in d.indices) {
        val text = d[i][3].lowercase()
        var trobat = false

        var j = 0
        while (j <= text.length - paraula.length && !trobat) {
            if (text.substring(j, j + paraula.length) == paraula) {
                trobat = true
            }
            j++
        }

        if (trobat) {
            println("${d[i][0]} → ${d[i][3]}")
        }
    }
}

fun cercarRangAnys(d: Array<Array<String>>) {
    print("Any inicial: ")
    val inici = llegirInt()
    print("Any final: ")
    val fi = llegirInt()

    println("\n--- Consoles entre $inici i $fi ---")
    for (i in d.indices) {
        val any = d[i][1].toInt()
        if (any in inici..fi) {
            println("${d[i][0]} → $any")
        }
    }
}

fun llegirChar(): Char {
    var valid = false
    var resultat = 'a'

    do {
        val text = readln()
        if (text.length == 1) {
            resultat = text[0].lowercaseChar()
            valid = true
        } else {
            print("Introdueix UNA sola lletra: ")
        }
    } while (!valid)

    return resultat
}


fun llegirInt(): Int {
    var valid = false
    var numero = 0
    do {
        val entrada = readln()
        val conv = entrada.toIntOrNull()
        if (conv != null) {
            numero = conv
            valid = true
        } else {
            print("Introdueix un nombre vàlid: ")
        }
    } while (!valid)
    return numero
}
