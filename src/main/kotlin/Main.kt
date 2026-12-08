
data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
)

data class Usuario(
    val id: Int,
    val nombre: String,
    val apellidos: String
)

data class Prestamo(
    val idLibro: Int,
    val idUsuario: Int,
    val fecha: String,
    var devuelto: Boolean = false
)

// Utilidades de entrada

fun leerTexto(mensaje: String): String {
    print(mensaje)
    return readln().trim()
}

fun leerEntero(mensaje: String): Int? {
    val texto = leerTexto(mensaje)
    val numero = texto.toIntOrNull()
    if (numero == null) println("Error: debes introducir un número válido.")
    return numero
}

// Registro

fun registrarLibro(libros: MutableList<Libro>) {
    val id = leerEntero("Identificador del libro: ") ?: return
    if (libros.any { it.id == id }) {
        println("Error: ya existe un libro con ese identificador.")
        return
    }
    val titulo = leerTexto("Título: ")
    if (titulo.isEmpty()) {
        println("Error: el título no puede estar vacío.")
        return
    }
    val autor = leerTexto("Autor: ")
    if (autor.isEmpty()) {
        println("Error: el autor no puede estar vacío.")
        return
    }
    libros.add(Libro(id, titulo, autor))
    println("Libro registrado correctamente.")
}

fun registrarUsuario(usuarios: MutableList<Usuario>) {
    val id = leerEntero("Identificador del usuario: ") ?: return
    if (usuarios.any { it.id == id }) {
        println("Error: ya existe un usuario con ese identificador.")
        return
    }
    val nombre = leerTexto("Nombre: ")
    if (nombre.isEmpty()) {
        println("Error: el nombre no puede estar vacío.")
        return
    }
    val apellidos = leerTexto("Apellidos: ")
    if (apellidos.isEmpty()) {
        println("Error: los apellidos no pueden estar vacíos.")
        return
    }
    usuarios.add(Usuario(id, nombre, apellidos))
    println("Usuario registrado correctamente.")
}

// Listados

fun listarLibros(libros: List<Libro>) {
    if (libros.isEmpty()) {
        println("No hay libros registrados.")
        return
    }
    for (libro in libros) {
        val estado = if (libro.disponible) "Disponible" else "Prestado"
        println("${libro.id} - ${libro.titulo} - ${libro.autor} - $estado")
    }
}

fun listarUsuarios(usuarios: List<Usuario>) {
    if (usuarios.isEmpty()) {
        println("No hay usuarios registrados.")
        return
    }
    for (usuario in usuarios) {
        println("${usuario.id} - ${usuario.nombre} ${usuario.apellidos}")
    }
}

// Préstamos

fun realizarPrestamo(
    libros: MutableList<Libro>,
    usuarios: List<Usuario>,
    prestamos: MutableList<Prestamo>
) {
    val idLibro = leerEntero("Identificador del libro: ") ?: return
    val idUsuario = leerEntero("Identificador del usuario: ") ?: return

    val libro = libros.find { it.id == idLibro }
    if (libro == null) {
        println("Error: el libro no existe.")
        return
    }
    val usuario = usuarios.find { it.id == idUsuario }
    if (usuario == null) {
        println("Error: el usuario no existe.")
        return
    }
    if (!libro.disponible) {
        println("Error: el libro ya está prestado.")
        return
    }
    val fecha = leerTexto("Fecha del préstamo (dd/mm/aaaa): ")
    if (fecha.isEmpty()) {
        println("Error: la fecha no puede estar vacía.")
        return
    }

    libro.disponible = false
    prestamos.add(Prestamo(idLibro, idUsuario, fecha))
    println("Préstamo registrado correctamente.")
}

fun devolverLibro(
    libros: MutableList<Libro>,
    prestamos: MutableList<Prestamo>
) {
    val idLibro = leerEntero("Identificador del libro: ") ?: return

    val libro = libros.find { it.id == idLibro }
    if (libro == null) {
        println("Error: el libro no existe.")
        return
    }
    if (libro.disponible) {
        println("Error: el libro no está prestado actualmente.")
        return
    }
    val prestamo = prestamos.find { it.idLibro == idLibro && !it.devuelto }
    if (prestamo == null) {
        println("Error: no existe un préstamo activo para ese libro.")
        return
    }

    libro.disponible = true
    prestamo.devuelto = true
    println("Libro devuelto correctamente.")
}

fun consultarPrestamosActivos(
    libros: List<Libro>,
    usuarios: List<Usuario>,
    prestamos: List<Prestamo>
) {
    val activos = prestamos.filter { !it.devuelto }
    if (activos.isEmpty()) {
        println("No hay préstamos activos.")
        return
    }
    for (p in activos) {
        val libro = libros.find { it.id == p.idLibro }
        val usuario = usuarios.find { it.id == p.idUsuario }
        println("Libro: ${libro?.titulo ?: "Desconocido"}")
        println("Usuario: ${usuario?.let { "${it.nombre} ${it.apellidos}" } ?: "Desconocido"}")
        println("Fecha préstamo: ${p.fecha}")
        println()
    }
}

// Búsqueda

fun buscarLibro(libros: List<Libro>) {
    val texto = leerTexto("Introduce texto a buscar: ")
    if (texto.isEmpty()) {
        println("Error: el texto de búsqueda no puede estar vacío.")
        return
    }
    val encontrados = libros.filter {
        it.titulo.contains(texto, ignoreCase = true) ||
                it.autor.contains(texto, ignoreCase = true)
    }
    if (encontrados.isEmpty()) {
        println("No se han encontrado libros con ese criterio.")
        return
    }
    for (libro in encontrados) {
        val estado = if (libro.disponible) "Disponible" else "Prestado"
        println("${libro.id} - ${libro.titulo} - ${libro.autor} - $estado")
    }
}

// Menú

fun mostrarMenu() {
    println()
    println("===== BIBLIOTECA =====")
    println("1. Registrar libro")
    println("2. Registrar usuario")
    println("3. Listar libros")
    println("4. Listar usuarios")
    println("5. Realizar préstamo")
    println("6. Devolver libro")
    println("7. Consultar préstamos activos")
    println("8. Buscar libro")
    println("0. Salir")
}

fun main() {
    val libros = mutableListOf<Libro>()
    val usuarios = mutableListOf<Usuario>()
    val prestamos = mutableListOf<Prestamo>()

    var opcion: Int?
    do {
        mostrarMenu()
        opcion = leerEntero("Elige una opción: ")
        println()
        when (opcion) {
            1 -> registrarLibro(libros)
            2 -> registrarUsuario(usuarios)
            3 -> listarLibros(libros)
            4 -> listarUsuarios(usuarios)
            5 -> realizarPrestamo(libros, usuarios, prestamos)
            6 -> devolverLibro(libros, prestamos)
            7 -> consultarPrestamosActivos(libros, usuarios, prestamos)
            8 -> buscarLibro(libros)
            0 -> println("¡Hasta pronto!")
            null -> {} // el error ya se mostró en leerEntero
            else -> println("Opción no válida.")
        }
    } while (opcion != 0)
}