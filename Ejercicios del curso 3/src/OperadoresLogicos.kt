class OperadoresLogicos {
    fun puedeConducir(edad: Int, tieneLicencia: Boolean) {
        if (edad >= 18 && tieneLicencia)
            println("Puede conducir")
        else
            println("No puede conducir")
    }
}