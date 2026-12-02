package Nivel1;

import java.util.Scanner;
public class EJ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuantos años tienes?");
        int edad = sc.nextInt();
        System.out.println("¿Cuanto cuesta la entrada?");
        double precio = sc.nextDouble();


        if(edad<=12){
            System.out.println("El precio final de la entrada es: " + precio*0.50);
        } else if(edad>=65){
            System.out.println("El precio final de la entrada es: " + precio*0.35);
        } else {
            System.out.println("No hay descuento, el precio es el mismo");
        }

    }
}
