class Funciones {
    // Sin parámetros ni retorno
    fun saludar() {
        println("Hola desde Kotlin")
    }

    // Con parámetros
    fun sumar(a: Int, b: Int) {
        println("Suma: ${a + b}")
    }

    // Con retorno
    fun multiplicar(a: Int, b: Int): Int {
        return a * b
    }

    // Retorno simplificado
    fun cuadrado(x: Int) = x * x
}
