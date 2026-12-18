package exercicios.listaVetores;

import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número inteiro: ");
            num[i] = sc.nextInt();
        }

        System.out.print("Ordem original: ");
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();

        System.out.print("Ordem inversa: ");
        for (int i = num.length - 1; i >= 0; i--) {
            System.out.print(num[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
