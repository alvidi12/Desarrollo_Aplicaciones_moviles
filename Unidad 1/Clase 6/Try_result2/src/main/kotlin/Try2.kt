import java.io.File
import java.io.FileNotFoundException
import java.io.IOException

fun main(){
    println("Ingrese el nombre o la ruta del archivo a leer")
    val nombreArchivo = readLine() ?: ""

    try{
        //Intentar leer el archivo si existe
        val contenido = File(nombreArchivo).readText()
        println("Contenido del archivo: \n$contenido")
    }catch (e: FileNotFoundException){
        //Se va a ejecutar si el archivo no existe
        println("Error. El archivo ->$nombreArchivo no existe!!.")
    }catch (e: Exception){
        //Cualquier errror inesperado
        println("Error inesperado: ${e.message}")
    }
}