package com.example.labo01

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("APP", "App iniciada")

        val programas = mutableListOf(
            "Notion 2026",
            "Facebook 2024",
            "VS Code 2026",
            "Spotify 2025",
            "IntelliJ IDEA 2026"
        )

        val pc = Computadora(
            procesador = "Intel i7",
            ramGb = 8,
            almacenamientoGb = 512,
            sistemaOperativo = "Windows 11",
            programasInstalados = programas
        )

        pc.encender()
        pc.actualizarRam(16)
        pc.actualizarAlmacenamiento(1024)
        pc.cambiarSistemaOperativo("Ubuntu 24.04")

        val programas2026 = pc.mostrarProgramasDelAnio("2026")
        programas2026.forEach {
            Log.d("PROGRAMAS_2026", it)
        }

        pc.apagar()

        val calc = Calculadora("Casio", 3, 25.99)

        Log.d("CALC", "Suma: ${calc.sumar(10.0, 5.0)}")
        Log.d("CALC", "Resta: ${calc.restar(10.0, 5.0)}")
        Log.d("CALC", "Multiplicación: ${calc.multiplicar(10.0, 5.0)}")

        try {
            Log.d("CALC", "División: ${calc.dividir(10.0, 2.0)}")
            Log.d("CALC", "División entre cero: ${calc.dividir(10.0, 0.0)}")
        } catch (e: IllegalArgumentException) {
            Log.d("CALC_ERROR", e.message ?: "Error desconocido")
        }

        val ciclo01 = listOf(
            Estudiante("Ana López", "00552424", "Programación de Dispositivos Móviles"),
            Estudiante("Carlos Pérez", "00051223", "Programación de Dispositivos Móviles"),
            Estudiante("María Gómez", "00185421", "Programación de Dispositivos Móviles"),
            Estudiante("Luis Hernández", "00885223", "Análisis numérico"),
            Estudiante("Sofía Martínez", "00005524", "Análisis numérico"),
            Estudiante("Jorge Ramírez", "00212322", "Análisis numérico"),
            Estudiante("Elena Castro", "00245622", "Análisis numérico")
        )

        val moviles = ciclo01.filter {
            it.asignatura == "Programación de Dispositivos Móviles"
        }

        Log.d("ESTUDIANTES_MOVILES", "Lista de estudiantes en Dispositivos Móviles:")
        moviles.forEach {
            Log.d("ESTUDIANTES_MOVILES", "${it.nombre} - ${it.carnet}")
        }
    }
}