import java.time.LocalDate;

public class Prestamo {
    private int id_prestamo;//ID unico del prestamo
    private Libro libro;//Libro prestado (composicion)
    private Usuario usuario;//Usuario que realiza el prestamo (composicion)
    private LocalDate fechaPrestamo;//Fecha del prestamo
    private LocalDate fechaDevolucion;//Fecha estimada de devolucion

    public Prestamo(int id_prestamo, Libro libro, Usuario usuario, LocalDate fechaPrestamo) {
        id_prestamo = id_prestamo; //Inicializa ID del prestamo
        libro = libro; //Asocia el libro al prestamo
        usuario = usuario; //Asocia el usuario al prestamo
        fechaPrestamo = fechaPrestamo; // Fecha de prestamo
        fechaDevolucion = fechaPrestamo.plusDays(14);//Devolucion a los 14 días
    }

    public int getId_prestamo() {
        return id_prestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }


    public String toString() {
        return "Prestamo #" + id_prestamo +
                " - Libro: " + libro.getTitulo() +
                " - Usuario: " + usuario.getNombre() +
                " - Fecha devolución: " + fechaDevolucion;
    }
}
