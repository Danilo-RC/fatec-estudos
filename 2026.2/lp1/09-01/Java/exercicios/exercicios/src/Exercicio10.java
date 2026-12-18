import java.util.Scanner;
public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double preco, desconto, precoTotal;
        System.out.print("Digite o preço do produto R$: ");
        preco = sc.nextDouble();
        if (preco > 100.00 && preco <= 500.00){
            desconto = preco * 0.10;
            precoTotal = preco - desconto;
            System.out.println("Valor original: R$" + preco);
            System.out.println("Percentual de desconto: 10%");
            System.out.println("Valor do desconto: R$" + desconto);
            System.out.println("Valor final: R$" + precoTotal);
        }
        else if (preco >500.00){
            desconto = preco * 0.15;
            precoTotal = preco - desconto;
            System.out.println("Valor original: R$" + preco);
            System.out.println("Percentual de desconto: 15%");
            System.out.println("Valor do desconto: R$" + desconto);
            System.out.println("Valor final: R$" + precoTotal);
        } else{
            desconto = 0;
            precoTotal = preco - desconto;
            System.out.println("Valor original: R$" + preco);
            System.out.println("Percentual de desconto: 0%");
            System.out.println("Valor do desconto: R$" + desconto);
            System.out.println("Valor final: R$" + precoTotal);
        }
        sc.close();
    }
}
