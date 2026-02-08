package exerciciocondicionais;

import java.util.Scanner;

public class ExercicioCondicionais {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem vindo ao programa!, vamos ver qual dos dois numeros inteiros é maior?");


        System.out.println("Por favor, Digite o primeiro numero:");
        int Num1 = scanner.nextInt();

        System.out.println("Agora Digite o Segundo numero: ");
        int Num2 = scanner.nextInt();

        if (Num1 > Num2) {
            System.out.println("O maior numero é: " + Num1);
        } else if (Num1 == Num2) {
            System.out.println("Os numeros são Iguais!");
        } else if (Num1 < Num2) {
            System.out.println("O maior Numero é:" + Num2);
        }

        scanner.close();


    }
}
