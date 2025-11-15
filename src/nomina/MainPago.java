package nomina;

import java.util.Scanner;

public class MainPago {
    public static void main(String[] args) {
        Pago pago = new Pago(); // isntancia - creacion del objeto
        Scanner sc = new Scanner(System.in); // instancia

        System.out.println("nombre: ");
        pago.nombre = sc.nextLine();

        System.out.println("numero horas: ");
        pago.numeroHoras = sc.nextInt();

    }
}
