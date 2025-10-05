//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca");

        //Agregar libro
        biblioteca.agregarLibro(new Libro(1, "Introducción a la POO", "Ana Pérez", 2));
        biblioteca.agregarLibro(new Libro(2, "Estructuras de Datos", "Carlos Gómez", 1));

        //Registrar usuario
        biblioteca.registrarUsuario(new Usuario(1, "María"));
        biblioteca.registrarUsuario(new Usuario(2, "Juan"));

        //Mostrar libro
        biblioteca.mostrarLibros();

        //Prestar
        biblioteca.prestarLibro(1, 1); //María pide libro 1
        biblioteca.prestarLibro(2, 2); //Juan pide libro 2

        //Mostrar prestamo
        biblioteca.mostrarPrestamos();

        //Devolver
        biblioteca.devolverLibro(1, 1); //María devuelve
        biblioteca.mostrarLibros();
    }
}