
import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num;
        System.out.print("Digite um número real: ");
        num = sc.nextDouble();

        if (num < 0) {
            System.out.println("Número Negativo");
        } else if (num > 0) {
            System.out.println("Número Positivo");
        } else {
            System.out.println("Número é 0");
        }
        sc.close();
    }
}
