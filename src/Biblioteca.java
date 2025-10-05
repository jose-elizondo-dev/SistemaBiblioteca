import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;

    private int contadorPrestamos = 1;

    public Biblioteca(String nombre) {
        nombre = nombre;
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    //Libros
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Libro buscarLibroPorId(int id_libro) {
        for (Libro libro : libros) {
            if (libro.getId_libro() == id_libro) {
                return libro;
            }
        }
        return null; //si no se encuentra el libro
    }

    public void mostrarLibros() {
        System.out.println("Catalogo de libros:");
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    //Usuarios
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarUsuarioPorId(int id_usuario) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId_usuario() == id_usuario) {
                return usuario;
            }
        }
        return null; //si no se encuentra el usuario
    }

    //Préstamos
    public boolean prestarLibro(int id_libro, int id_usuario) {
        //Busca el libro y el usuario en las listas
        Libro libro = buscarLibroPorId(id_libro);
        Usuario usuario = buscarUsuarioPorId(id_usuario);

        if (libro == null || usuario == null) return false;//Verifica existencia

        //Verifica que el usuario pueda pedir prestamo y que haya copias disponibles
        if (!usuario.puedePedirPrestamo() || !libro.prestar()) {
            return false;//Prestamo no permitido
        }

        //Crea un nuevo prestamo con fecha actual y lo agrega a la lista
        Prestamo prestamo = new Prestamo(contadorPrestamos++, libro, usuario, java.time.LocalDate.now());
        //Incrementa los prestamos activos del usuario
        usuario.incrementarPrestamos();
        //Agrega el prestamo a la lista de prestamos de la biblioteca
        prestamos.add(prestamo);
        //Muestra mensaje de confirmacion
        System.out.println("Prestamo realizado: " + prestamo);
        return true;//Indica que el prestamo fue exitoso
    }


    public boolean devolverLibro(int id_libro, int id_usuario) {
        Libro libro = buscarLibroPorId(id_libro);
        Usuario usuario = buscarUsuarioPorId(id_usuario);

        if (libro == null || usuario == null) return false;

        libro.devolver();
        usuario.disminuirPrestamos();
        System.out.println("Devolucion realizada: " + libro.getTitulo());
        return true;
    }

    public void mostrarPrestamos() {
        System.out.println("Lista de prestamos:");
        for (Prestamo prestamo : prestamos) {
            System.out.println(prestamo);
        }
    }
}
