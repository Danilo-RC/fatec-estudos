import java.util.Scanner;

public class Exercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num, num1;
        int op;
        System.out.print("Digite um número: ");
        num = sc.nextDouble();
        System.out.print("Digite outro número: ");
        num1 = sc.nextDouble();
        System.out.println("Escolha uma operação: ");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        op = sc.nextInt();
        
        switch (op) {
            case 1:
                System.out.println("Resultado: " + (num + num1));
                break;
            case 2:
                System.out.println("Resultado: " + (num - num1));
                break;
            case 3:
                System.out.println("Resultado: " + (num * num1));
                break;
            case 4:
                if (num1 == 0) { 
                    System.out.println("Não é possível dividir por 0");
                } else {
                    System.out.println("Resultado: " + (num / num1));
                }
                break;
            default:
                System.out.println("Valor inválido");
                break;
            }
        sc.close();
    }
}
