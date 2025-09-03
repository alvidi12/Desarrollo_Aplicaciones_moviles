fun main(){
    //Numero entero
    val a: Int = 7
    val b: Int = 2
    val c: Long =9L //Sufijo de la 'L' para datos de tipo 'Long'

    val suma = a+b
    val resta = a-b
    val prod = a*b
    val divEntero = a/b
    val mod = a%b //residuo o modulo de una division

    //Division real: Convertir al menos un caracter Double a Float
    val divReal = a.toDouble() / b

    var contador = 10 //var para poder modificarlo
    contador++ //para sumar 1
    contador-- //para restar 1
    println("suma = $suma, resta = $resta, division = $prod, residuo = $mod, division entera = $divEntero, division real = $divReal, contador = $contador")
}