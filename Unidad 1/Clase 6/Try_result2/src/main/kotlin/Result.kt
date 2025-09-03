//Ingreso de un coreo correctamente
fun validarEmail(email: String): Result<String>{
    //Verificamos el correo que tenga @ y .
    return if(email.contains("@") && email.contains(".")) {
        //Si ambas condiciones se cumplen es exitoso
        Result.success(email)
    }else{
        Result.failure(Exception("Formato de correo invalido, vuelve a intentar"))
    }
}

//Funcion principal
fun main(){
    println("Ingresa tu correo electronico")
    val correo = readLine() ?: ""

    validarEmail(correo)
        .onSuccess { println("El correo es válido $it") }
        .onFailure { println("Error: ${it.message}") }

    //Fin
}