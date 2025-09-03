fun main() {
    //Conversiones: de tipos de datos
    val textoNumero = "123" //String que representa a un entero
    val n1 = textoNumero.toInt() //Convierte a un dato tipo Int
    val n2 = textoNumero.toDouble() //Convierte a un Double o decimal
    val n3 = textoNumero.toString() //42 ="42"

    val peligro = "abc" //No es numero valido
    val convertidoSeguro = peligro.toIntOrNull() //entrega valor NULO si no hay numeros

    println("n1 = $n1, n2 = $n2, n3 = $n3")
    println("Convertido seguro = $convertidoSeguro")
}