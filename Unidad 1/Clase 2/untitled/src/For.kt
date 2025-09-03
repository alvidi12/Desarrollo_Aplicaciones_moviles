fun main(){
    val edades: List<Int> = listOf(18, 20, 15, 30, 26, 20)
    for(i in 1..3){ //123
        println("Intento $i")
    }

    for(edad in edades){ //Recorre cada elemento de la lista
        println("Edad: $edad")
    }
}