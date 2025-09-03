class Videojuego(
    private val nombre: String,
    private val genero: String,
    private val anio: Int,
    private val desarrollador: String,
    private val precio: Int
): Producto(){ //Parte para llamar a la clase hija
    //Implementar el contrato
    override fun description(): String{
        return "$nombre ($genero, $anio) - $desarrollador - $$precio CLP"
    }

    //opcional precioFinal
    override fun precioFinal(): Int {
        return (precio*1.19).toInt()
    }

    //Metodo exlusivo de la clase
    fun esRetro(): Boolean{
        return anio<2010 //True
    }
}