fun main(){

    val r = 1..5 //Rango cerrado 1,2,3,4,5
    val dentro = 3 in r //True
    val fuera = 10 in r //False

    //Paso y orden descendente
    val pares = 0..10 step 2 //0,2,4,6,8,10 (salto de 2 en 2)
    val descendente = 5 downTo 1 // 5,4,3,2,1

    //Opcion 1 con for para ver orden en numeros
    for(i in 4 downTo 1) println(i)
    //Opcion 2 como lista

    //Rangos en caracteres
    val letras = 'a'..'z' //Rango de tipo char de un caracter a otro del abecedario
    val esLetra = 'k' in letras //True

    //Rangos iterables
    val primero = r.first //1
    val ultimo = r.last //5
    val tamanio = r.count() //5
    val paresComoLista = pares.toList()//[]

    //Recorrer un rango con un For
    var suma = 0
    for (n in r){
        suma += n //15: suma todos los numeros del rango desde el 1+2+3...
    }

    println("dentro = $dentro, fuera = $fuera, pares = $pares, suma = $suma, descendente = $descendente, esLetra = $esLetra")
    println("primero = $primero, ultimo = $ultimo, tamaño = $tamanio, paresComoLista = $paresComoLista")

}