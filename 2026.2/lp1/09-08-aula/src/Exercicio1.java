
import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sal, desconto, total;
        int i = 0;
        while (i < 4) {

            System.out.print("Digite o seu salário: ");
            sal = sc.nextDouble();
            i++;
            if (sal < 2000.00) {
                desconto = sal * 0.085;
                System.out.println("Desconto do INSS: " + desconto);
            } else {
                desconto = sal * 0.11;
                System.out.println("Desconto do INSS: " + desconto);
            }
        }
        sc.close();
    }

}
