public class Usuario {
    private int id_usuario;
    private String nombre;
    private int prestamosActivos;

    public Usuario(int id_usuario, String nombre) {
        id_usuario = id_usuario; //Inicializa el ID
        nombre = nombre; //Inicializa el nombre
        prestamosActivos = 0; //Inicialmente no tiene prestamos
    }
    //Metodo para verificar si el usuario puede pedir otro prestamo
    public boolean puedePedirPrestamo() {
        //Limita la cantidad maxima de prestamos activos a 3
        return prestamosActivos < 3;
    }
    //Metodo para incrementar los prestamos activos
    public void incrementarPrestamos() {
        prestamosActivos++;
    }
    // Metodo para disminuir los prestamos activos
    public void disminuirPrestamos() {
        if (prestamosActivos > 0) prestamosActivos--;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public String getNombre() {
        return nombre;
    }


    public String toString() {
        return "[" + id_usuario + "] " + nombre + " (Prestamos activos: " + prestamosActivos + ")";
    }
}

