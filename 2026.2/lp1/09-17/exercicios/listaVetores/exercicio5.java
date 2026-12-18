package exercicios.listaVetores;

import java.util.Scanner;

public class exercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número inteiro: ");
            num[i] = sc.nextInt();
        }

        System.out.print("Digite um valor para pesquisar: ");
        int valorPesquisa = sc.nextInt();

        int posicaoEncontrada = -1;

        for (int i = 0; i < num.length; i++) {
            if (num[i] == valorPesquisa) {
                posicaoEncontrada = i;
                break;
            }
        }

        if (posicaoEncontrada != -1) {
            System.out.println("Valor encontrado na posição: " + posicaoEncontrada);
        } else {
            System.out.println("Valor não encontrado.");
        }

        sc.close();
    }
}
