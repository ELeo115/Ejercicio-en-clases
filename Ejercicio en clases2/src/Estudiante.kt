class Estudiante(
    val nombre: String,
    val notas: MutableList<Double> = mutableListOf()
) {

    fun promedio(): Double {
        return if (notas.isNotEmpty()) {
            notas.average()
        } else {
            0.0
        }
    }

    fun notaMasAlta(): Double {
        return if (notas.isNotEmpty()) {
            notas.maxOrNull() ?: 0.0
        } else {
            0.0
        }
    }
    fun notaMasBaja(): Double {
        return if (notas.isNotEmpty()) {
            notas.minOrNull() ?: 0.0
        } else {
            0.0
        }
    }
    fun obtenerNivel(): String {
        val promedio = promedio()
        return when {
            promedio >= 90 -> "Excelente"
            promedio >= 60 -> "Aprobado"
            else -> "Reprobado"
        }
    }
    fun agregarNota(nota: Double) {
        if (nota in 0.0..100.0) {
            notas.add(nota)
        } else {
            println("La nota $nota no es válida para $nombre. Debe estar entre 0 y 100.")
        }
    }
}
