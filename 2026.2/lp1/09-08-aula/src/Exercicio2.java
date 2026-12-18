
import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double custo, margemLucro, precoVenda;
        char resp = 'S';

        while (resp != 'N' && resp != 'n') {
            System.out.print("Digite o preço de custo do produto R$: ");
            custo = sc.nextDouble();

            System.out.print("Digite a margem de lucro (em %): ");
            margemLucro = sc.nextDouble();

            precoVenda = custo + (custo * (margemLucro / 100));

            System.out.println("O preço de venda é R$: " + precoVenda);

            System.out.print("Deseja continuar a execução? (S/N): ");
            resp = sc.next().charAt(0);
        }

        sc.close();
    }
}
