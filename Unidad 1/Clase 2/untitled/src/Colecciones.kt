fun main(){
    //List: admite datos duplicados, y conserva el orden
    val nombres: List<String> = listOf("Francisco","Javiera","Eliecer","Francisco")
    println("Lista de nombres nombres: $nombres")

    //Set: no admite repeticiones
    val nombresUnicos: Set<String> = nombres.toSet()
    println("Lista de Set unicos: $nombresUnicos")

    //MAP: clave valor ()Json
    //Nombre : Curso
    val cursos: Map<String, String> = mapOf(
        "Benjamín " to " Aplicaciones móviles",
        "Eliecer" to "Fullstack II",
        "Eliecer" to "Aplicaciones móviles",
    )
    println("Map: $cursos")

    //Acceso a un valor por la clave
    println("Curso de Benjamín: ${cursos["Benjamín"]}")
    println("Curso de Eliecer: ${cursos["Eliecer"]}")
}