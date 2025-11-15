package ejercicio1;

public class Semaforo {
    public static void main(String[] args) {
        String colorSemaforo = "rosado";
        boolean estadoSemaforo = false;
        if(estadoSemaforo){
            if(colorSemaforo.equals("verde")){
                System.out.println("puede avanzar");
            }else if(colorSemaforo.equals("rojo")){
                System.out.println("detenerse");
            }else if(colorSemaforo.equals("amarillo")){
                System.out.println("Alistarse.. atento");
            }else{
                System.out.println("Esta dañado...");
            }
        }else{
            System.out.println("esta apagado....");
        }


    }
}
