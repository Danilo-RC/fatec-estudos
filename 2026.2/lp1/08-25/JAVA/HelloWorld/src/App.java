import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println("Olá, Mundo!");
        float a, b, soma, sub, div, mult, porc;
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número");
        //a = recebe o valor informado pelo usuário
        a = sc.nextInt();
        System.out.println("Digite o segundo número");
        //b = recebe o valor informado pelo usuário
        b = sc.nextInt();
        
        soma = a + b;
        sub = a - b;
        div = a / b;
        mult = a * b;
        porc = (a / b) * 100.0f;

        System.out.println("Soma, Resultado: " + soma);
        System.out.println("Subtração, Resultado: " + sub);
        System.out.println("Divisão, Resultado: " + div);
        System.out.println("Multiplicação, Resultado: " + mult);
        System.out.println("Porcentagem, Resultado: " + porc);

        sc.close();
    }
}
