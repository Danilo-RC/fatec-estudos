import java.util.Scanner;

public class Exercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, altura, imc;
        
        System.out.print("Digite seu peso (kg): ");
        peso = sc.nextDouble();
        
        System.out.print("Digite sua altura (M): ");
        altura = sc.nextDouble();
        
        imc = peso / (altura * altura);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 25.0) {
            System.out.println("Peso normal");
        } else if (imc < 30.0) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidade");
        }
        
        sc.close();
    }
}