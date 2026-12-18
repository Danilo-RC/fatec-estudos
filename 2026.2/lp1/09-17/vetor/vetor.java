
import java.util.Scanner;

public class vetor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int a, b, c, d, e;// variáveis
        int[] vet = new int[5];// um vetor com 5 posições

        // Atribuindo valor a uma posição do vetor
        // vet[0] = 55;
        for (int i = 0; i < 5; i++) {
            System.out.print("Informe um número inteiro: ");
            vet[i] = sc.nextInt();

        }

        for (int i = 0; i < vet.length; i++) {
            System.out.print(" | " + vet[i]);
        }
        sc.close();
    }
}
