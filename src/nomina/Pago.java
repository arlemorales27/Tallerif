package nomina;

public class Pago {
    String nombre;
    int  numeroHoras;
    int ValorHora;

    float calcularHoras(){
        return numeroHoras * ValorHora;
    }

    String mostrarDatosPersonales(){
        return nombre;
    }
}
