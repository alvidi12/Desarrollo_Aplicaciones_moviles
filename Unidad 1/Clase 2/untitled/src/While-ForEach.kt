fun main(){
    val edades: List<Int> = listOf(18, 20, 15, 30, 26, 20)
    var i = 0
    while (i <edades.size){ //Cuenta mientras el valor sea menor que el tamaño de la lista
        println("While -> edad [${i}] = ${edades[i]}") //Imprimimos por indice
        i++ //Incrementamos el contador
    }

    //ForEach
    edades.forEach { e -> println("ForEach -> Edad: $e") } //Omite imprimir la posicion de los valores en la lista
}