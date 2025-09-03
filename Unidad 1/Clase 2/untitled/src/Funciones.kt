//Funcion tradicional:  Nombre variable (argumento: tipo de dato): tipo de retorno
fun esMayorDeEdad(edad: Int): Boolean{
    return edad >= 18
}

//Funciones de una sola expresion
fun doble(n: Int) = n*2

//Funcion de orden superior: una funcion que recibe otra funcion como argumento para poder ejecutar
fun aplicarLista(numeros: List<Int>, operacion: (Int)->Int): List<Int>{
    //Operacion que toma un int de otra funcion y retorna otro int
    return numeros.map(operacion) //Aplicando la funcion a cada elemento
}

fun main(){
    println("20 es un adulto: ${esMayorDeEdad(20)}")

    println("Doble de 7: ${doble(7)}")

    //Lambda: anonima y se ejecuta de forma automatica
    val triple:(Int)-> Int = {n -> n*3} //Parametro - resultado

    val base= listOf(1, 2, 3)
    val triplicados = aplicarLista(base, triple)
    println("triplicados: $triplicados")

}