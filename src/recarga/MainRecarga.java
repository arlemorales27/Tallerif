package recarga;

public class MainRecarga {
    public static void main(String[] args) {
        Recarga recarga = new Recarga(); // intancia
        recarga.celular = "31378271";
        recarga.valorRecarga = 20000.0;
        recarga.operador = "Movistar";

        recarga.recargar();
        System.out.println(recarga.toString());
    }
}
