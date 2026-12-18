
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número inteiro: ");
        numero = sc.nextInt();

        if (numero == 0) {
            System.out.println("O número é 0.");
        } else if (numero % 2 == 0) {
            System.out.println("O número " + numero + " é par.");
        } else {
            System.out.println("O número " + numero + " é ímpar.");
        }
        sc.close();
    }
}
