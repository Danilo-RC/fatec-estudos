
import java.util.Scanner;

public class Exercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, num1;
        System.out.print("Digite um número inteiro: ");
        num = sc.nextInt();
        System.out.print("Digite outro número inteiro: ");
        num1 = sc.nextInt();

        if (num == num1) {
            System.out.println("Os números são iguais");
        } else if (num > num1) {
            System.out.println("O Primeiro número digitado é maior que o segundo");
        } else {
            System.out.println("O Segundo número digitado é maior que o primeiro");
        }
        sc.close();
    }
}
