class Consola(
    private val modelo: String,
    private val fabricante: String,
    private val precio: Int,
    private val stock: Int
): Producto(){
    //Descripcion
    override fun description(): String{
        return "🎮 $modelo de $fabricante - $$precio CLP ($stock unidades disponibles)"
    }

    //Precio final
    override fun precioFinal(): Int{
        //10% de descuento
        return (precio*0.9).toInt()
    }

    //Si tiene stock
    fun tieneStock(): Boolean{
        return stock > 0
    }
}