package Nivel1;

import java.util.Scanner;

public class EJ3 {
    public static void main(String[] args) {
        Scanner kb = new Scanner (System.in);

        int N;

        System.out.println("Introduce un numero entero positivo: ");
        N = kb.nextInt();

        for (int i = 1; i <= N; i++){
            System.out.println(i);
        }

        if(N<0){
            System.out.println("No se puede realizar la cuenta");
        }
    }
}
