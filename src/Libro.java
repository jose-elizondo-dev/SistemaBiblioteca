public class Libro {
    private int id_libro;
    private String titulo;
    private String autor;
    private int copiasDisponibles;

    public Libro(int id_libro, String titulo, String autor, int copiasDisponibles) {
        id_libro = id_libro; //Inicializa el ID
        titulo = titulo; //Título del libro
        autor = autor; //Autor del libro
        copiasDisponibles = copiasDisponibles; //Numero de copias disponibles para prestamo
    }

    // Metodo para prestar una copia del libro
    public boolean prestar() {
        // Verifica si hay copias disponibles
        if (copiasDisponibles > 0) {
            copiasDisponibles--;//Reduce la cantidad de copias
            return true;//Indica que el préstamo se pudo realizar
        }
        return false;//No hay copias disponibles
    }

    //Metodo para devolver una copia del libro
    public void devolver() {
        copiasDisponibles++;// Incrementa la cantidad de copias disponibles

    }

    //Getters: permiten acceder a los atributos sin modificarlos directamente
    public int getId_libro() {
        return id_libro;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    @Override
    public String toString() {
        return "[" + id_libro + "] " + titulo + " - " + autor + " (Copias: " + copiasDisponibles + ")";
    }
}
