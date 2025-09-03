fun main(){
    //Val null
    val apellido: String? = "Villarroel Díaz"

    //1. Safe call = llamada segura -> Solo se ejecuta si NO es NULL
    println("1) Safe call")
    println(apellido?.length)
    //Como apellido es null, retorna null

    //2. Elvis Operator (?:) ->Asigna el valor por defecto si este es NULL = 0
    println("2) Safe call")
    val longitud = apellido?.length ?:0
    println("longitud con Elvis: ${longitud}")

    //3. NNA o Null Not Assertion (!!) -> asegurando que este dato no va a ser nulo
    //NPE o NullPointException
    //try catch
    println("3) NNA !!")
    try {
        println(apellido!!.length) //Asegeurando que el dato no es null -> NPE
    }catch (e:NullPointerException){
        println("Error el apellido es null y causó este NPE")
    }


}