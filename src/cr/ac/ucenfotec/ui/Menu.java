package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.tl.Controller;
import cr.ac.ucenfotec.utils.Utils;


public class Menu {
    private Controller controller;

    public Menu() {
        this.controller = new Controller();
    }

    public void iniciar() {
        Utils.limpiarPantalla();
        System.out.println("=== SISTEMA DE GESTIÓN BIBLIOTECARIA ===");

        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = Utils.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> gestionarLibros();
                case 2 -> gestionarUsuarios();
                case 3 -> gestionarPrestamos();
                case 4 -> mostrarReportes();
                case 0 -> salir();
                default -> Utils.mostrarMensaje("Opción inválida. Intente nuevamente.");
            }

            if (opcion != 0) {
                Utils.pausa();
                Utils.limpiarPantalla();
            }
        } while (opcion != 0);
    }

    private void mostrarMenuPrincipal() {
        Utils.mostrarSeparador();
        System.out.println("MENÚ PRINCIPAL");
        System.out.println("1. Gestión de Libros");
        System.out.println("2. Gestión de Usuarios");
        System.out.println("3. Gestión de Préstamos");
        System.out.println("4. Reportes y Consultas");
        System.out.println("5. Información del Sistema");
        System.out.println("0. Salir");
    }

    private void gestionarLibros() {
        int opcion;
        do {
            Utils.mostrarSeparador();
            System.out.println("GESTIÓN DE LIBROS");
            System.out.println("1. Agregar Libro");
            System.out.println("2. Ver Catálogo Completo");
            System.out.println("3. Buscar Libro por ID");
            System.out.println("4. Cargar Libros desde BD");
            System.out.println("0. Volver al Menú Principal");

            opcion = Utils.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> controller.agregarLibro();
                case 2 -> controller.mostrarCatalogo();
                case 3 -> controller.buscarLibro();
                case 4 -> controller.cargarLibrosBD();
                case 0 -> Utils.mostrarMensaje("Volviendo al menú principal...");
                default -> Utils.mostrarMensaje("Opción inválida.");
            }

            if (opcion != 0) {
                Utils.pausa();
            }
        } while (opcion != 0);
    }

    private void gestionarUsuarios() {
        int opcion;
        do {
            Utils.mostrarSeparador();
            System.out.println("GESTIÓN DE USUARIOS");
            System.out.println("1. Registrar Usuario");
            System.out.println("2. Listar Usuarios");
            System.out.println("3. Buscar Usuario por ID");
            System.out.println("4. Cargar Usuarios desde BD");
            System.out.println("0. Volver al Menú Principal");

            opcion = Utils.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> controller.registrarUsuario();
                case 2 -> controller.mostrarUsuarios();
                case 3 -> controller.buscarUsuario();
                case 4 -> controller.cargarUsuariosBD();
                case 0 -> Utils.mostrarMensaje("Volviendo al menú principal...");
                default -> Utils.mostrarMensaje("Opción inválida.");
            }

            if (opcion != 0) {
                Utils.pausa();
            }
        } while (opcion != 0);
    }

    private void gestionarPrestamos() {
        int opcion;
        do {
            Utils.mostrarSeparador();
            System.out.println("GESTIÓN DE PRÉSTAMOS");
            System.out.println("1. Realizar Préstamo");
            System.out.println("2. Realizar Devolución");
            System.out.println("3. Ver Préstamos Activos");
            System.out.println("4. Ver Historial de Préstamos");
            System.out.println("0. Volver al Menú Principal");

            opcion = Utils.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> controller.realizarPrestamo();
                case 2 -> controller.realizarDevolucion();
                case 3 -> controller.mostrarPrestamosActivos();
                case 4 -> controller.mostrarHistorialPrestamos();
                case 0 -> Utils.mostrarMensaje("Volviendo al menú principal...");
                default -> Utils.mostrarMensaje("Opción inválida.");
            }

            if (opcion != 0) {
                Utils.pausa();
            }
        } while (opcion != 0);
    }

    private void mostrarReportes() {
        controller.mostrarReportes();
    }


    private void salir() {
        Utils.mostrarMensaje("\nGracias por usar el Sistema de Gestión Bibliotecaria");
    }
}