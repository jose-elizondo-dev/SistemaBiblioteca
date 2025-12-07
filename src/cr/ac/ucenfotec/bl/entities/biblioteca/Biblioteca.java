package cr.ac.ucenfotec.bl.entities.biblioteca;

import cr.ac.ucenfotec.bl.entities.libro.Libro;
import cr.ac.ucenfotec.bl.entities.prestamo.Prestamo;
import cr.ac.ucenfotec.bl.entities.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;


public class Biblioteca {
    private String nombre;
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;
    private int contadorPrestamos;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.contadorPrestamos = 1;
    }

    // Getters
    public String getNombre() { return nombre; }
    public List<Libro> getLibros() { return new ArrayList<>(libros); }
    public List<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }
    public List<Prestamo> getPrestamos() { return new ArrayList<>(prestamos); }

    // Gestión de Libros
    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro.getTitulo());
    }

    public Libro buscarLibroPorId(int idLibro) {
        for (Libro libro : libros) {
            if (libro.getIdLibro() == idLibro) {
                return libro;
            }
        }
        return null;
    }

    // Gestión de Usuarios
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }

    public Usuario buscarUsuarioPorId(int idUsuario) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdUsuario() == idUsuario) {
                return usuario;
            }
        }
        return null;
    }

    // Gestión de Préstamos
    public boolean prestarLibro(int idLibro, int idUsuario) {
        Libro libro = buscarLibroPorId(idLibro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (libro == null || usuario == null) {
            System.out.println("Libro o usuario no encontrado");
            return false;
        }

        if (!usuario.puedePedirPrestamo()) {
            System.out.println("El usuario ha alcanzado el límite de préstamos (3)");
            return false;
        }

        if (!libro.isDisponible()) {
            System.out.println("El libro no está disponible");
            return false;
        }

        // Realizar préstamo
        libro.prestar();
        usuario.incrementarPrestamos();
        Prestamo prestamo = new Prestamo(contadorPrestamos++, libro, usuario);
        prestamos.add(prestamo);

        System.out.println("Préstamo realizado exitosamente: " + prestamo);
        return true;
    }

    public boolean devolverLibro(int idLibro, int idUsuario) {
        Libro libro = buscarLibroPorId(idLibro);
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (libro == null || usuario == null) {
            System.out.println("Libro o usuario no encontrado");
            return false;
        }

        // Buscar préstamo activo
        Prestamo prestamoActivo = null;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getLibro().getIdLibro() == idLibro &&
                    prestamo.getUsuario().getIdUsuario() == idUsuario &&
                    prestamo.isActivo()) {
                prestamoActivo = prestamo;
                break;
            }
        }

        if (prestamoActivo == null) {
            System.out.println("No se encontró un préstamo activo para este libro y usuario");
            return false;
        }

        // Realizar devolución
        libro.devolver();
        usuario.disminuirPrestamos();
        prestamoActivo.marcarDevuelto();

        System.out.println("Devolución realizada: " + libro.getTitulo());
        return true;
    }

    // Métodos de visualización
    public void mostrarCatalogo() {
        System.out.println("\n=== CATÁLOGO DE LIBROS ===");
        if (libros.isEmpty()) {
            System.out.println("No hay libros en el catálogo");
        } else {
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    public void mostrarUsuarios() {
        System.out.println("\n=== USUARIOS REGISTRADOS ===");
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println(usuario);
            }
        }
    }

    public void mostrarPrestamosActivos() {
        System.out.println("\n=== PRÉSTAMOS ACTIVOS ===");
        boolean hayActivos = false;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.isActivo()) {
                System.out.println(prestamo);
                hayActivos = true;
            }
        }
        if (!hayActivos) {
            System.out.println("No hay préstamos activos");
        }
    }

    @Override
    public String toString() {
        return "Biblioteca: " + nombre +
                " | Libros: " + libros.size() +
                " | Usuarios: " + usuarios.size() +
                " | Préstamos: " + prestamos.size();
    }
}