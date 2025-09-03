abstract class Producto {
    //Creando una clase abstracta para que las clases hijas la implementen

    //Metodo o fun abstracto = si o si se debe implementar
    abstract fun description(): String

    //Metodo que va a ser opcional = open
    open fun precioFinal(): Int = 0

}