class Curso(
    val nombre: String,
    val estudiantes: MutableList<Estudiante> = mutableListOf()
) {
    fun promedioGeneral(): Double {
        return if (estudiantes.isNotEmpty()) {
            estudiantes.map { it.promedio() }.average()
        } else {
            0.0
        }
    }
    fun estudiantesAprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() >= 60 }
    }
    fun estudiantesReprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() < 60 }
    }
    fun mejorEstudiante(): Estudiante {
        return estudiantes.maxByOrNull { it.promedio() }
            ?: Estudiante("Sin estudiantes")
    }
    fun generarReporte() {
        println("\n========== REPORTE DEL CURSO ==========")
        println("Curso: $nombre")
        println("Promedio general del curso: ${"%.2f".format(promedioGeneral())}")
        println("---------------------------------------")

        for (estudiante in estudiantes) {
            println("Estudiante: ${estudiante.nombre}")
            println("Notas: ${estudiante.notas}")
            println("Promedio: ${"%.2f".format(estudiante.promedio())}")
            println("Nota más alta: ${estudiante.notaMasAlta()}")
            println("Nota más baja: ${estudiante.notaMasBaja()}")
            println("Nivel: ${estudiante.obtenerNivel()}")
            println("---------------------------------------")
        }
        println("Estudiantes aprobados: ${estudiantesAprobados().size}")
        for (aprobado in estudiantesAprobados()) {
            println("- ${aprobado.nombre} (${ "%.2f".format(aprobado.promedio()) })")
        }
        println("\nEstudiantes reprobados: ${estudiantesReprobados().size}")
        for (reprobado in estudiantesReprobados()) {
            println("- ${reprobado.nombre} (${ "%.2f".format(reprobado.promedio()) })")
        }
        val mejor = mejorEstudiante()
        println("\nMejor estudiante: ${mejor.nombre} con promedio ${"%.2f".format(mejor.promedio())}")
        println("=======================================")
    }
}