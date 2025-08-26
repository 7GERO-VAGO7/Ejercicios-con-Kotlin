package Ejercicios

open class Telefono(var luzPantallaEncendida: Boolean = false) {
    open fun encender() {
        luzPantallaEncendida = true
    }

    fun apagar() {
        luzPantallaEncendida = false
    }

    fun verificarLuzPantalla() {
        val estado = if (luzPantallaEncendida) "encendida" else "apagada"
        println("La luz de la pantalla del teléfono está $estado.")
    }
}

class TelefonoPlegable(var estaPlegado: Boolean = true) : Telefono() {
    override fun encender() {
        if (!estaPlegado) {
            luzPantallaEncendida = true
        }
    }

    fun plegar() {
        estaPlegado = true
    }

    fun desplegar() {
        estaPlegado = false
    }
}

fun main() {
    val nuevoTelefonoPlegable = TelefonoPlegable()

    nuevoTelefonoPlegable.encender()
    nuevoTelefonoPlegable.verificarLuzPantalla()
    nuevoTelefonoPlegable.desplegar()
    nuevoTelefonoPlegable.encender()
    nuevoTelefonoPlegable.verificarLuzPantalla()
}
