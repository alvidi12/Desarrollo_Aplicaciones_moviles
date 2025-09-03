class Usuario(
    private val nombre: String,
    private val edad: Int
){
    //Lista de usuarios
    private val biblioteca = mutableListOf<Videojuego>()

    //Funcion para agregar un videojuego
    fun agregarVideojuego(v : Videojuego){
        biblioteca.add(v)
    }

    //Mostrar la biblioteca de juegos
    fun mostrarBiblioteca(): String{
        if(biblioteca.isEmpty()) return "No hay videojuego"
        //else
        return biblioteca.joinToString(separator = "\n"){juego ->
            "${juego.description()}"
        }
    }

    //Mostrar juegos favoritos por categoria
    fun mostrarFavoritosPorGenero(genero: String): List<Videojuego>{
        return biblioteca.filter { it.description().contains(genero, ignoreCase = true) }
    }

    //Funcion de orden superior (funcion sobre otra funcion
    fun obtenerResumen(): String{
        return "Usuario: $nombre, ($edad años) \nJuegos: ${mostrarBiblioteca()}"
    }
}