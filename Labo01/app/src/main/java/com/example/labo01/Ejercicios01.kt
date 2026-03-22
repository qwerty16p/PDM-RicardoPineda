package com.example.labo01

import android.util.Log

class Computadora(
    val procesador: String,
    var ramGb: Int,
    var almacenamientoGb: Int,
    var sistemaOperativo: String,
    val programasInstalados: MutableList<String>
) {

    fun encender() {
        Log.d("COMPUTADORA", "La computadora está encendida.")
    }

    fun apagar() {
        Log.d("COMPUTADORA", "La computadora está apagada.")
    }

    fun actualizarRam(nuevaRam: Int) {
        if (nuevaRam > 0) {
            ramGb = nuevaRam
            Log.d("COMPUTADORA", "RAM actualizada a $ramGb GB.")
        } else {
            Log.d("COMPUTADORA", "La RAM debe ser mayor que 0.")
        }
    }

    fun actualizarAlmacenamiento(nuevoAlmacenamiento: Int) {
        if (nuevoAlmacenamiento > 0) {
            almacenamientoGb = nuevoAlmacenamiento
            Log.d("COMPUTADORA", "Almacenamiento actualizado a $almacenamientoGb GB.")
        } else {
            Log.d("COMPUTADORA", "El almacenamiento debe ser mayor que 0.")
        }
    }

    fun cambiarSistemaOperativo(nuevoSO: String) {
        if (nuevoSO.isNotBlank()) {
            sistemaOperativo = nuevoSO
            Log.d("COMPUTADORA", "Sistema operativo cambiado a $sistemaOperativo.")
        } else {
            Log.d("COMPUTADORA", "El sistema operativo no puede estar vacío.")
        }
    }

    fun mostrarProgramasDelAnio(anio: String): List<String> {
        return programasInstalados.filter { it.contains(anio) }
    }
}

class Calculadora(
    val marca: String,
    val aniosDeVida: Int,
    var precio: Double
) {

    fun sumar(a: Double, b: Double): Double = a + b

    fun restar(a: Double, b: Double): Double = a - b

    fun multiplicar(a: Double, b: Double): Double = a * b

    fun dividir(a: Double, b: Double): Double {
        if (b == 0.0) {
            throw IllegalArgumentException("No se puede dividir entre cero.")
        }
        return a / b
    }
}

data class Estudiante(
    val nombre: String,
    val carnet: String,
    val asignatura: String
)