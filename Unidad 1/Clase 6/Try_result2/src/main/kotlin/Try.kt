fun main(){
    //Try Catch
    println("Bienvenido a Puerto Game Móvil")
    println("Ingrese el monto a recargar a la carpeta")

    try{
        //Solicitar al user ingresar un dato
        //!! No admite valores nulos:
        val entrada = readLine()

        //Convertimos a int o lanzamos una excepcion
        val monto = entrada?.toInt() ?: throw Exception("Entrada vacía, por favor agrega un valor")

        //Que no ingrese = 0
        if (monto <=0){
            //Lanzar otra excepcion
            throw IllegalArgumentException("El valor debe ser mayor a 0")
        }

        //Si el usuario ingresa un dato Ok
        println("Recarga exitosa $$monto CLP")

    }catch(e: NumberFormatException){
        println("Error. Debes ingresar un dato numérico")
    }catch(e: IllegalArgumentException){
        println("Error inesperado: ${e.message}")
    //finally se ejecuta si o si
    }finally {
        println("Gracias por recargar con PuertoGame Móvil")
    }
}