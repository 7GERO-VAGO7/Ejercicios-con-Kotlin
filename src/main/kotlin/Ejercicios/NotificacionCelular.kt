package Ejercicios

fun main() {
    val notificacionesMañana = 51
    val notificacionesTarde = 135

    mostrarResumenNotificaciones(notificacionesMañana)
    mostrarResumenNotificaciones(notificacionesTarde)
}

fun mostrarResumenNotificaciones(cantidadMensajes: Int) {
    if (cantidadMensajes < 100) {
        println("Tienes $cantidadMensajes notificaciones.")
    } else {
        println("¡Tu teléfono está explotando! Tienes 99+ notificaciones.")
    }
}
