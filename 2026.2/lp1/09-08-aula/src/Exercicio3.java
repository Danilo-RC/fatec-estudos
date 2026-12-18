
import java.util.Scanner;

public class Exercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.println("--- Aluno " + i + " ---");

            double soma = 0;
            for (int j = 1; j <= 4; j++) {
                System.out.print("Digite a nota " + j + ": ");
                soma += sc.nextDouble();
            }

            double media = soma / 4.0;
            System.out.printf("Média: %.2f - Situação: ", media);

            if (media >= 7.0) {
                System.out.println("Aluno promovido");
            } else if (media >= 4.0) {
                System.out.println("Aluno em exame");
            } else {
                System.out.println("Aluno retido");
            }
            System.out.println();
        }

        sc.close();
    }
}
