package cr.ac.ucenfotec.bl.entities.prestamo;

import cr.ac.ucenfotec.bl.entities.libro.Libro;
import cr.ac.ucenfotec.bl.entities.usuario.Usuario;
import java.time.LocalDate;


public class Prestamo {
    private int idPrestamo;
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(int idPrestamo, Libro libro, Usuario usuario) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;       // AGREGACIÓN: El libro existe independientemente
        this.usuario = usuario;   // AGREGACIÓN: El usuario existe independientemente
        this.fechaPrestamo = LocalDate.now();
        this.activo = true;
    }

    // Getters
    public int getIdPrestamo() { return idPrestamo; }
    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public boolean isActivo() { return activo; }

    public void marcarDevuelto() {
        this.activo = false;
        this.fechaDevolucion = LocalDate.now();
    }

    @Override
    public String toString() {
        String estado = activo ? "ACTIVO" : "DEVUELTO";
        String fechaDev = fechaDevolucion != null ?
                fechaDevolucion.toString() : "Pendiente";
        return String.format("Préstamo #%d | Libro: %s | Usuario: %s | Fecha: %s | Estado: %s",
                idPrestamo, libro.getTitulo(), usuario.getNombre(),
                fechaPrestamo, estado);
    }
}