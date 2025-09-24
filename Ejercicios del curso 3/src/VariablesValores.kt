class VariablesValores {
    var contador = 0
    val pi = 3.1416
    companion object {
        const val VERSION = "1.0" // Constante  para de clase
    }

    fun incrementar() {
        contador++
        println("Contador: $contador")
    }
}
