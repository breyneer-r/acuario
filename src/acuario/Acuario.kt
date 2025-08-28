package Acuario

import kotlin.math.PI

open class Acuario(open var largo: Int = 100, open var ancho: Int = 20, open var alto: Int = 40) {

    open var volumen: Int
        get() = ancho * largo * alto / 1000
        set(value) {
            alto = (value * 1000) / (ancho * largo)
        }

    open val forma = "rectángulo"

    open var agua: Double
        get() = volumen * 0.9
        set(value) {
            alto = ((value * 1000) / (ancho * largo)).toInt()
        }

    init {
        println("inicializando acuario")
    }

    constructor(numeroDePeces: Int) : this() {
        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }

    fun imprimirTamanio() {
        println(forma)
        println("Ancho: $ancho cm " +
                "Largo: $largo cm " +
                "Alto: $alto cm ")
        println("Volumen: $volumen l Agua: $agua l (${agua/volumen*100.0}% lleno)")
    }

}

class TanqueTorre(override var alto: Int, var diametro: Int) :
    Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override var volumen: Int
        get() = ((ancho / 2.0) * (largo / 2.0) * alto / 1000 * PI).toInt()
        set(value) {
            alto = ((value * 1000) / (PI * (ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override var agua: Double
        get() = volumen * 0.8
        set(value) {
            alto = ((value * 1000) / (PI * (ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override val forma = "cilindro"
}