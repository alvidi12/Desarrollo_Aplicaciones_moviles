fun main(){
    val nombre = "andy" //String
    val curso = "aplicaciones moviles con kotlin"

    //Concatenacion (+) y template
    //Concatenacion
    val saludo1 = "Hola " + nombre + ", Bienvenido a el curso de" + curso

    //Template
    val saludo2 = "Hola $nombre, bienvenido al curso de $curso" //Mas legible, evita cometer los errores de concatenacion(comillas, puntos, etc)

    //Expresiones
    val modulo = 5
    val mensaje = "Hoy veremos ${modulo*2} ejemplos de codigo." //5*2

    //Metodos de String
    val largo = nombre.length //Longitud del texto
    val sub = nombre.substring(0, 3) //Mar subcadena
    val mayus = nombre.uppercase() // May..
    val minus = nombre.lowercase() //Min..

    //Raw texto multilinea: texto organizado, Json, HTML, SQL """ """ = texto en bloque
    val bloque = """
        Linea 1 = $nombre
        Linea 2 = $curso
        (Los saltos de linea se preservan en RAW)
    """.trimIndent() //Elimina los espacios en blanco, trimIndent indentacion

    println(saludo1)
    println(saludo2)
    println(mensaje)
    println("largo = $largo, sub = $sub, mayus = $mayus, minus = $minus")
    println(bloque)
}