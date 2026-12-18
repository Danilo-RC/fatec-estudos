
import java.util.Scanner;

public class Escolha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mes;

        System.out.print("Digite o número do mês:");
        mes = sc.nextInt();

        /*
		if(mes == 1) {
			System.out.println("Janeiro");
		}
		else if(mes == 2) {
			System.out.println("Fevereiro");
		}
		else if (mes == 3) {
			System.out.println("Março");
		}
		else if (mes == 4) {
			System.out.println("Abril");
		}
		else if (mes == 5) {
			System.out.println("Maio");
		}
		else if (mes == 6) {
			System.out.println("Junho");
		}
		else if (mes == 7) {
			System.out.println("Julho");
		}
		else if (mes == 8) {
			System.out.println("Agosto");
		}
		else if (mes == 9) {
			System.out.println("Setembro");
		}
		else {
			System.out.println("Valor inválido");
		}
         */
        switch (mes) {
            case 1:
                System.out.println("Janeiro");
                break;
            case 2:
                System.out.println("Fevereiro");
                break;
            case 3:
                System.out.println("Março");
                break;
            case 4:
                System.out.println("Abril");
                break;
            case 5:
                System.out.println("Maio");
                break;
            case 6:
                System.out.println("Junho");
                break;
            case 7:
                System.out.println("Julho");
                break;
            case 8:
                System.out.println("Agosto");
                break;
            case 9:
                System.out.println("Setembro");
                break;
            default:
                System.out.println("Valor inválido");
                break;
        }
        sc.close();
    }
}
