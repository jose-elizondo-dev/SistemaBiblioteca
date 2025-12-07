package cr.ac.ucenfotec.tl;

import cr.ac.ucenfotec.bl.entities.biblioteca.Biblioteca;
import cr.ac.ucenfotec.bl.entities.libro.Libro;
import cr.ac.ucenfotec.bl.entities.usuario.Usuario;
import cr.ac.ucenfotec.bl.entities.prestamo.Prestamo;
import cr.ac.ucenfotec.bl.logic.GestorLibro;
import cr.ac.ucenfotec.bl.logic.GestorUsuario;
import cr.ac.ucenfotec.bl.logic.GestorPrestamo;
import cr.ac.ucenfotec.utils.Utils;

import java.util.ArrayList;
import java.util.List;


public class Controller {
    private Biblioteca biblioteca;
    private GestorLibro gestorLibro;
    private GestorUsuario gestorUsuario;
    private GestorPrestamo gestorPrestamo;

    public Controller() {
        this.biblioteca = new Biblioteca("Biblioteca Central UCR");
        this.gestorLibro = new GestorLibro();
        this.gestorUsuario = new GestorUsuario();
        this.gestorPrestamo = new GestorPrestamo();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        try {
            cargarLibrosDesdeBD();
            cargarUsuariosDesdeBD();
            System.out.println("Sistema inicializado correctamente");
        } catch (Exception e) {
            System.out.println("Advertencia: " + e.getMessage());
        }
    }

    // ========== OPERACIONES DE LIBROS ==========

    public void agregarLibro() {
        try {
            Utils.mostrarSeparador();
            System.out.println("AGREGAR NUEVO LIBRO");

            String titulo = Utils.leerCadena("Título: ");
            String autor = Utils.leerCadena("Autor: ");

            // Registrar en BD y obtener ID automático
            int idGenerado = gestorLibro.registrarLibro(titulo, autor);

            // Crear libro con el ID generado y agregar a biblioteca
            Libro libro = new Libro(idGenerado, titulo, autor, true);
            biblioteca.agregarLibro(libro);

            Utils.mostrarMensaje("Libro agregado exitosamente. ID asignado: " + idGenerado);

        } catch (Exception e) {
            Utils.mostrarMensaje("Error al agregar libro: " + e.getMessage());
        }
    }

    public void buscarLibro() {
        Utils.mostrarSeparador();
        System.out.println("BUSCAR LIBRO POR ID");
        int id = Utils.leerEntero("ID del libro a buscar: ");

        Libro libro = biblioteca.buscarLibroPorId(id);
        if (libro != null) {
            Utils.mostrarMensaje("Libro encontrado: " + libro);
        } else {
            Utils.mostrarMensaje("No se encontró un libro con ID: " + id);
        }
    }

    public void mostrarCatalogo() {
        Utils.mostrarSeparador();
        System.out.println("CATALOGO DE LIBROS");
        biblioteca.mostrarCatalogo();
    }

    public void cargarLibrosBD() {
        try {
            Utils.mostrarMensaje("Cargando libros desde base de datos...");
            int cantidad = cargarLibrosDesdeBD();
            Utils.mostrarMensaje( cantidad + " libros cargados desde BD");
        } catch (Exception e) {
            Utils.mostrarMensaje("Error al cargar libros: " + e.getMessage());
        }
    }

    private int cargarLibrosDesdeBD() throws Exception {
        ArrayList<Libro> librosBD = gestorLibro.obtenerCatalogoCompleto();
        int contador = 0;

        for (Libro libro : librosBD) {
            // Solo agregar si no existe
            if (biblioteca.buscarLibroPorId(libro.getIdLibro()) == null) {
                biblioteca.agregarLibro(libro);
                contador++;
            }
        }
        return contador;
    }

    // ========== OPERACIONES DE USUARIOS ==========

    public void registrarUsuario() {
        try {
            Utils.mostrarSeparador();
            System.out.println("REGISTRAR NUEVO USUARIO");

            String nombre = Utils.leerCadena("Nombre: ");

            // Registrar en BD y obtener ID automático
            int idGenerado = gestorUsuario.registrarUsuario(nombre);

            // Crear usuario con el ID generado y registrar en biblioteca
            Usuario usuario = new Usuario(idGenerado, nombre, 0);
            biblioteca.registrarUsuario(usuario);

            Utils.mostrarMensaje("Usuario registrado exitosamente. ID asignado: " + idGenerado);

        } catch (Exception e) {
            Utils.mostrarMensaje("Error al registrar usuario: " + e.getMessage());
        }
    }

    public void buscarUsuario() {
        Utils.mostrarSeparador();
        System.out.println("BUSCAR USUARIO POR ID");
        int id = Utils.leerEntero("ID del usuario a buscar: ");

        Usuario usuario = biblioteca.buscarUsuarioPorId(id);
        if (usuario != null) {
            Utils.mostrarMensaje("Usuario encontrado: " + usuario);
        } else {
            Utils.mostrarMensaje("No se encontró un usuario con ID: " + id);
        }
    }

    public void mostrarUsuarios() {
        Utils.mostrarSeparador();
        System.out.println("USUARIOS REGISTRADOS");
        biblioteca.mostrarUsuarios();
    }

    public void cargarUsuariosBD() {
        try {
            Utils.mostrarMensaje("Cargando usuarios desde base de datos...");
            int cantidad = cargarUsuariosDesdeBD();
            Utils.mostrarMensaje(cantidad + " usuarios cargados desde BD");
        } catch (Exception e) {
            Utils.mostrarMensaje("Error al cargar usuarios: " + e.getMessage());
        }
    }

    private int cargarUsuariosDesdeBD() throws Exception {
        ArrayList<Usuario> usuariosBD = gestorUsuario.obtenerTodosUsuarios();
        int contador = 0;

        for (Usuario usuario : usuariosBD) {
            // Solo agregar si no existe
            if (biblioteca.buscarUsuarioPorId(usuario.getIdUsuario()) == null) {
                biblioteca.registrarUsuario(usuario);
                contador++;
            }
        }
        return contador;
    }

    // ========== OPERACIONES DE PRÉSTAMOS ==========

    public void realizarPrestamo() {
        try {
            Utils.mostrarSeparador();
            System.out.println("REALIZAR PRÉSTAMO");


            biblioteca.mostrarCatalogo();
            Utils.mostrarMensaje("");
            biblioteca.mostrarUsuarios();

            int idLibro = Utils.leerEntero("\nID del libro: ");
            int idUsuario = Utils.leerEntero("ID del usuario: ");

            boolean exito = biblioteca.prestarLibro(idLibro, idUsuario);
            if (exito) {
                // Actualizar estado en BD
                gestorLibro.actualizarEstadoLibro(idLibro, false);

                // Registrar préstamo en BD
                Prestamo ultimoPrestamo = obtenerUltimoPrestamo();
                if (ultimoPrestamo != null) {
                    gestorPrestamo.registrarPrestamo(ultimoPrestamo);
                }

                // Actualizar préstamos activos del usuario en BD
                Usuario usuario = biblioteca.buscarUsuarioPorId(idUsuario);
                if (usuario != null) {
                    gestorUsuario.actualizarPrestamosActivos(idUsuario, usuario.getPrestamosActivos());
                }

                Utils.mostrarMensaje("Préstamo realizado exitosamente!");
            } else {
                Utils.mostrarMensaje("No se pudo realizar el préstamo. Verifique la disponibilidad o límites.");
            }
        } catch (Exception e) {
            Utils.mostrarMensaje("Error al realizar préstamo: " + e.getMessage());
        }
    }

    public void realizarDevolucion() {
        try {
            Utils.mostrarSeparador();
            System.out.println("REALIZAR DEVOLUCIÓN");

            biblioteca.mostrarPrestamosActivos();

            int idLibro = Utils.leerEntero("\nID del libro a devolver: ");
            int idUsuario = Utils.leerEntero("ID del usuario: ");

            boolean exito = biblioteca.devolverLibro(idLibro, idUsuario);
            if (exito) {
                // Actualizar estado en BD
                gestorLibro.actualizarEstadoLibro(idLibro, true);

                // Actualizar préstamos activos del usuario en BD
                Usuario usuario = biblioteca.buscarUsuarioPorId(idUsuario);
                if (usuario != null) {
                    gestorUsuario.actualizarPrestamosActivos(idUsuario, usuario.getPrestamosActivos());
                }

                Utils.mostrarMensaje("Devolución realizada exitosamente!");
            } else {
                Utils.mostrarMensaje("No se pudo realizar la devolución. Verifique los datos.");
            }
        } catch (Exception e) {
            Utils.mostrarMensaje("Error al realizar devolución: " + e.getMessage());
        }
    }

    public void mostrarPrestamosActivos() {
        Utils.mostrarSeparador();
        System.out.println("PRÉSTAMOS ACTIVOS");
        biblioteca.mostrarPrestamosActivos();
    }

    public void mostrarHistorialPrestamos() {
        Utils.mostrarSeparador();
        System.out.println("HISTORIAL DE PRÉSTAMOS");
        List<Prestamo> prestamos = biblioteca.getPrestamos();
        if (prestamos.isEmpty()) {
            System.out.println("No hay préstamos registrados en el sistema");
        } else {
            for (Prestamo prestamo : prestamos) {
                System.out.println(prestamo);
            }
        }
    }

    private Prestamo obtenerUltimoPrestamo() {
        List<Prestamo> prestamos = biblioteca.getPrestamos();
        if (prestamos.isEmpty()) {
            return null;
        }
        return prestamos.get(prestamos.size() - 1);
    }

    // ========== REPORTES E INFORMACIÓN ==========

    public void mostrarReportes() {
        Utils.mostrarSeparador();
        System.out.println("REPORTES DEL SISTEMA");

        // Estadísticas básicas
        System.out.println("=== ESTADÍSTICAS DEL SISTEMA ===");
        System.out.println("Total de libros: " + biblioteca.getLibros().size());
        System.out.println("Total de usuarios: " + biblioteca.getUsuarios().size());
        System.out.println("Total de préstamos: " + biblioteca.getPrestamos().size());

        // Préstamos activos
        long prestamosActivos = biblioteca.getPrestamos().stream()
                .filter(Prestamo::isActivo)
                .count();
        System.out.println("Prestamos activos: " + prestamosActivos);

        // Libros disponibles vs prestados
        long librosDisponibles = biblioteca.getLibros().stream()
                .filter(Libro::isDisponible)
                .count();
        long librosPrestados = biblioteca.getLibros().size() - librosDisponibles;
        System.out.println("Libros disponibles: " + librosDisponibles);
        System.out.println("Libros prestados: " + librosPrestados);

        // Mostrar detalles
        Utils.mostrarMensaje("");
        biblioteca.mostrarCatalogo();
        Utils.mostrarMensaje("");
        biblioteca.mostrarUsuarios();
        Utils.mostrarMensaje("");
        biblioteca.mostrarPrestamosActivos();
    }



    // ========== MÉTODOS DE ACCESO PARA PRUEBAS ==========

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }
}