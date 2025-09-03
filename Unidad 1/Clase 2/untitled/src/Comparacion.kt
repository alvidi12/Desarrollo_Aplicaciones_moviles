fun main(){
    val a: Int? = 1000
    val b: Int? = 1000 //Caja: proceso de cambiar un primitivo a otro valor

    println(a==b) //true porque es el mismo valor
    println(a===b) //false =compara la procedencia del valor o si vienen de la misma caja

    val s1 = "kotlin"
    val s2 = "kotlin"

    println(s1==s2) //True
    println(s1===s2) //True no realiza la diferencia
}