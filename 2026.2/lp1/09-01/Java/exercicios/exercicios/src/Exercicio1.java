
import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Digite um número inteiro: ");
        num = sc.nextInt();
        System.out.println("Número digitado: " + num);
        System.out.println("Antecessor: " + (num - 1));
        System.out.println("Sucessor: " + (num + 1));

        sc.close();
    }
}
