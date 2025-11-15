package nomina;

import javax.swing.*;

public class MainPago2 {
    public static void main(String[] args) {
        Pago pago = new Pago();
        pago.nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");

        pago.numeroHoras = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero horas: "));
    }
}
