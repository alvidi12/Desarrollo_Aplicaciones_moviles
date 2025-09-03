fun main() {
    val edadNoNula: Int = 20 //Es un entero y dato primitivo = No puede ser null
    val edadNula: Int? = null //Puede ser un null por el signo "?"
    //Java View Machine "JVM" Null = Lo convierte en objeto y deja de ser un dato primitivo = Box o caja
    //Primitivos = Int, Boolean, Double

    //Llamada segura
    val dobleEdad = edadNula?.times(2) //Times = *

    //Elvis = Provee un valor por defecto cuando el lado izquierdo es null
    val edadEfectiva = edadNula ?: 18 // 18 seria el valor usado

    println("edadNoNula = $edadNoNula, dobleEdad = $dobleEdad, edadEfectiva = $edadEfectiva")
}