fun main(){
    val mayorDeEdad = true
    val tienePermiso = false

    val puedeEntrar = mayorDeEdad && tienePermiso //And: true %% fasle = false
    val entrarPorExepcion = mayorDeEdad || tienePermiso //Or
    val negacion = !mayorDeEdad //NOT !true = false

    println("puede entrar = $puedeEntrar, entrar por excepcion = $entrarPorExepcion, negacion = $negacion")

}