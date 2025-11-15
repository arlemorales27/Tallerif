// src/ejswitch/Ejercicio2.java
package ejswitch;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccione su operador (1. Movistar, 2. Claro, 3. Tigo):");
        int opcion = scanner.nextInt();
        String operador = switch (opcion) {
            case 1 -> "Movistar";
            case 2 -> "Claro";
            case 3 -> "Tigo";
            default -> "Desconocido";
        };

        System.out.println("Ingrese el monto a recargar:");
        int valorRecarga = scanner.nextInt();

        int saldo = 20000 + recargar(valorRecarga);

        System.out.println("Operador: " + operador);
        System.out.println(mostrarMensaje("ha sido recargado con éxito, saldo " + saldo));
    }

    public static int recargar(int valorRecarga) {
        return valorRecarga;
    }

    public static String mostrarMensaje(String mensaje) {
        return mensaje;
    }
}
