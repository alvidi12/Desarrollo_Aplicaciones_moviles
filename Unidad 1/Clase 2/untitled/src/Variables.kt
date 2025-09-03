//Variables

fun main(){
    //val no permite cambiar su valor 'constante´
    val nombre: String = "Kotlin" //constante String

    val version = "2.0"

    //Variable que si puede cambiar su valor
    var year = 2025
    year = year +1

    //Literales numericos con guines bajo para mejorar la legibilidad
    val grande = 1_000_000

    //Impresion de nuestras variables
    println("Hola $nombre, $version, $year, cifra grande = $grande")
}