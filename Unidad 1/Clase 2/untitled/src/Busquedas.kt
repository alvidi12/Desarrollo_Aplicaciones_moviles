fun main(){
    val edades = listOf(18, 20, 15, 30, 26, 20)
    //Busquedas
    val primeraMayor18 = edades.find {it > 18}
    println("Primer dato mayor a 18: $primeraMayor18")

    val HayMenores = edades.any {it < 18} //Existe algun menor de edad
    println("Hay menor: $HayMenores")

    val todosAdultos = edades.all {it >= 18}
    println("Todos los mayores: $todosAdultos")

    val edadesDobles = edades.map {it * 2}
    println("Edades dobles x2: $edadesDobles")

    //Filtro
    val soloAdultos = edades.filter { it >=18 }
    println("Filtrado solo adultos: $soloAdultos")

    //Reduccion/suma
    val suma = edades.sum()
    println("Suma toddas las edades: $suma")

    val promedio = edades.average()
    println("Promedio de las edades: $promedio")

}