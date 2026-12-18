package exercicios.listaVetores;

import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[15];

        System.out.print("Digite um número inteiro: ");
        num[0] = sc.nextInt();

        int maior = num[0];
        int menor = num[0];
        int posicaoMaior = 0;
        int posicaoMenor = 0;

        for (int i = 1; i < num.length; i++) {
            System.out.print("Digite um número inteiro: ");
            num[i] = sc.nextInt();

            if (num[i] > maior) {
                maior = num[i];
                posicaoMaior = i;
            }
            if (num[i] < menor) {
                menor = num[i];
                posicaoMenor = i;
            }
        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Posicao : " + posicaoMaior);
        System.out.println("Menor valor: " + menor);
        System.out.println("Posicao : " + posicaoMenor);

        sc.close();
    }
}
