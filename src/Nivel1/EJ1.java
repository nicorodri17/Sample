package Nivel1;

import java.util.Scanner;

public class EJ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe un numero entero: ");
        int num = sc.nextInt();

        if(num>0){
            System.out.println("El numero es positivo");
        } else if(num<0) {
            System.out.println("El numero es negativo");
        } else {
            System.out.println("El numero es 0");
        }
    }
}
