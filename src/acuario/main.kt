package Acuario

fun construirAcuario() {
    val acuario1 = Acuario()
    acuario1.imprimirTamanio()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamanio()

    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamanio()

    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamanio()

    val acuario6 = Acuario(numeroDePeces = 29)
    acuario6.imprimirTamanio()

    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamanio()
    acuario7.volumen = 70
    acuario7.imprimirTamanio()

    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamanio()

    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamanio()
}

fun main() {
    construirAcuario()
}