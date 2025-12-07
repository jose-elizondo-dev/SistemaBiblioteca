package cr.ac.ucenfotec.bl.entities.libro;


public class Libro {
    private int idLibro;
    private String titulo;
    private String autor;
    private boolean disponible;

    // Constructor para cuando el ID es generado por la BD
    public Libro(String titulo, String autor) {
        this.idLibro = 0; // 0 indica que el ID será generado por la BD
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    // Constructor para cuando ya tenemos el ID (al cargar desde BD)
    public Libro(int idLibro, String titulo, String autor, boolean disponible) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = disponible;
    }

    // Getters
    public int getIdLibro() { return idLibro; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponible() { return disponible; }

    // Setters (necesarios para cuando la BD asigna el ID)
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

    // Métodos controlados para cambiar el estado
    public boolean prestar() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    public void devolver() {
        disponible = true;
    }

    @Override
    public String toString() {
        String estado = disponible ? "DISPONIBLE" : "PRESTADO";
        return String.format("[%d] %s - %s (%s)", idLibro, titulo, autor, estado);
    }
}