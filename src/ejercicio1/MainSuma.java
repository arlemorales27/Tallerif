package ejercicio1;

public class MainSuma {
    public static void main(String[] args) {
        Suma suma = new Suma(); // crear el objeto -instancia
        suma.numero1 = 10;
        suma.numero2 = 20;
        int resultado = suma.numero1+suma.numero2;

        System.out.println(suma.sumar());
        System.out.println(resultado);
    }
}
