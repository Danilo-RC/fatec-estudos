package exercicios;

import java.util.Scanner;

public class exercicio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] p1 = new double[5];
        double[] p2 = new double[5];
        double[] m = new double[5];
        String[] nome = new String[5];
        int[] vet = new int[5]; // aluno

        for (int i = 0; i < vet.length; i++) {
            System.out.print("Informe o nome do aluno: ");
            nome[i] = sc.next();
            System.out.print("Digite a P1 do aluno: ");
            p1[i] = sc.nextDouble();
            System.out.print("Digite a P1 do aluno: ");
            p2[i] = sc.nextDouble();
            m[i] = (p1[i] + p2[i]) / 2;
            System.out.print("Nome: " + nome[i] + "\nMédia: " + m[i] + "\n");
        }
        sc.close();
    }
}
