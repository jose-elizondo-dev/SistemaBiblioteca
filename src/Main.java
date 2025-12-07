import cr.ac.ucenfotec.ui.Menu;

/**
 * Clase principal del Sistema de Gestión Bibliotecaria
 * Punto de entrada de la aplicación con arquitectura MVC
 */
public class Main {
    public static void main(String[] args) {
        try {
            Menu menu = new Menu();
            menu.iniciar();
        } catch (Exception e) {
            System.err.println("Error crítico al iniciar la aplicación: " + e.getMessage());

        }
    }
}