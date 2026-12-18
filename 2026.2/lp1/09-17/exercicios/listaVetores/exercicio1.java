package exercicios.listaVetores;

import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] num = new double[8];
        double som = 0;
        double media;
        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número real: ");
            num[i] = sc.nextDouble();
            som += num[i];
        }

        media = som / num.length;

        System.out.println("Somatório: " + som);
        System.out.println("Média: " + media);

        sc.close();
    }
}
