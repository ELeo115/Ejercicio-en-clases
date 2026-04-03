fun main() {
    val estudiante1 = Estudiante("Amsi")
    estudiante1.agregarNota(95.0)
    estudiante1.agregarNota(88.0)
    estudiante1.agregarNota(92.0)

    val estudiante2 = Estudiante("Figueroa")
    estudiante2.agregarNota(70.0)
    estudiante2.agregarNota(65.0)
    estudiante2.agregarNota(60.0)

    val estudiante3 = Estudiante("JH")
    estudiante3.agregarNota(50.0)
    estudiante3.agregarNota(55.0)
    estudiante3.agregarNota(58.0)

    val estudiante4 = Estudiante("Engelbert")
    estudiante4.agregarNota(100.0)
    estudiante4.agregarNota(98.0)
    estudiante4.agregarNota(96.0)

    val curso = Curso("Programación")
    curso.estudiantes.add(estudiante1)
    curso.estudiantes.add(estudiante2)
    curso.estudiantes.add(estudiante3)
    curso.estudiantes.add(estudiante4)
    curso.generarReporte()
}