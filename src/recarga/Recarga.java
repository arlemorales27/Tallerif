package recarga;

public class Recarga {
    String celular;
    double valorRecarga;
    String operador;

    void recargar(){
        System.out.println("Recargando..." + celular);
    }

    @Override
    public String toString() {
        return "Recarga{" +
                "celular='" + celular + '\'' +
                ", valorRecarga=" + valorRecarga +
                ", operador='" + operador + '\'' +
                '}';
    }
}
