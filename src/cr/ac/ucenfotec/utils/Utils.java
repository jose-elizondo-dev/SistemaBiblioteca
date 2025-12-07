package cr.ac.ucenfotec.utils;

import java.util.Scanner;


public class Utils {
    private static Scanner scanner = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Error: Debe ingresar un número entero.");
            System.out.print(mensaje);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return valor;
    }

    public static String leerCadena(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void pausa() {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }

    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void mostrarSeparador() {
        System.out.println("\n" + "=".repeat(50));
    }
}