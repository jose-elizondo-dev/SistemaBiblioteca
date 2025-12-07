package cr.ac.ucenfotec.bl.entities.usuario;


public class Usuario {
    private int idUsuario;
    private String nombre;
    private int prestamosActivos;

    // Constructor para cuando el ID es generado por la BD
    public Usuario(String nombre) {
        this.idUsuario = 0; // 0 indica que el ID será generado por la BD
        this.nombre = nombre;
        this.prestamosActivos = 0;
    }

    // Constructor para cuando ya tenemos el ID (al cargar desde BD)
    public Usuario(int idUsuario, String nombre, int prestamosActivos) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.prestamosActivos = prestamosActivos;
    }

    // Getters
    public int getIdUsuario() { return idUsuario; }
    public String getNombre() { return nombre; }
    public int getPrestamosActivos() { return prestamosActivos; }

    // Setters
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    // Lógica de negocio encapsulada
    public boolean puedePedirPrestamo() {
        return prestamosActivos < 3;
    }

    public void incrementarPrestamos() {
        if (puedePedirPrestamo()) {
            prestamosActivos++;
        }
    }

    public void disminuirPrestamos() {
        if (prestamosActivos > 0) {
            prestamosActivos--;
        }
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - Préstamos activos: %d/3",
                idUsuario, nombre, prestamosActivos);
    }
}