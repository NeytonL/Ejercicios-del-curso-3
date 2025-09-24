class CondicionalWhen {
    fun mostrarOpcion(opcion: Int) {
        when (opcion) {
            1 -> println("Opción 1")
            2 -> println("Opción 2")
            3, 4 -> println("Opción 3 o 4")
            else -> println("Opción no válida")
        }
    }

}