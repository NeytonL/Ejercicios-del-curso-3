fun main (args: Array<String>) {

    // Instanciando los objetos
    var datos = tiposDeDatos()
    var variables = VariablesValores()
    var operadoresComparacion = OperadoresComparacion()
    var condicionales = CondicionalIfElse()
    var condicionalWhen = CondicionalWhen()
    var operadoresLogicos = OperadoresLogicos()
    var bucles = Bucles()
    var funciones = Funciones()


    // Usando metodos
    datos.mostrarTipos()
    variables.incrementar()
    operadoresComparacion.comparar(1,2)
    condicionales.verificarEdad(10)
    condicionalWhen.mostrarOpcion(2)
    operadoresLogicos.puedeConducir(1,false)


    bucles.ejemploFor()
    bucles.ejemploWhile()
    bucles.ejemploDoWhile()


    funciones.saludar()
    funciones.sumar(10,10)
    funciones.cuadrado(2)
    funciones.multiplicar(10,100)
}