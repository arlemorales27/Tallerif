package ejercicio1;

import java.util.Scanner;

public class Auth {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("clave: ");
        String clave = lector.nextLine();

        System.out.println("correo: ");
        String correo = lector.nextLine();

        if(clave.equals("1234") && correo.equals("juan@gmail.com")){
            System.out.println("Bienvenido al sistema");
        }else{
            System.out.println("credenciales incorrectas");
        }
    }
}
