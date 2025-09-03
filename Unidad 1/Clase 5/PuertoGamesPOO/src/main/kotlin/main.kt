fun main(){

    //Crear videojuegos
    val fifa = Videojuego("Fifa 25", "Deporte", 2025, "EA Sport", 45000)
    val resident = Videojuego("Resident Evil", "Acción Terror", 2000, "Campon", 15000)
    val GTA = Videojuego("GTA VI", "Acción", 2026, "Rockstar Games", 65000)

    //Creamos consolas
    val ps5 = Consola("Play Station 5", "Sony", 500000, 5)
    val xbox = Consola("Xbox serie X", "Microsoft", 400000, 0)

    //Crear user
    val usuario = Usuario("Endy", 29)

    //Agregar videojuegos a la cuenta user
    usuario.agregarVideojuego(v=fifa)
    usuario.agregarVideojuego(v=resident)
    usuario.agregarVideojuego(v=GTA)

    //Resumen de usuario
    println(usuario.obtenerResumen())

    //Filtrar x genero
    println("Filtro por genero")
    usuario.mostrarFavoritosPorGenero("Acción").forEach {
        println("-${it.description()}")
    }

    //Lista interna de main
    val productos: List<Producto> = listOf(fifa, resident, GTA, ps5, xbox)

    //Verificar disponibilidad
    println("Verificando disponibilidad")
    if (ps5.tieneStock()) println("${ps5.description()} está disponible")
    if (!xbox.tieneStock()) println("${xbox.description()} No está disponible")

    //Mostrar juegos retro
    println("Juegos retro")
    productos.filterIsInstance<Videojuego>().filter{ it.esRetro()}.forEach{
        println("${it.description()}")
    }
}