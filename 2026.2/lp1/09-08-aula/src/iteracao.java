import java.util.Scanner;

public class iteracao {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		int numero;
		
		System.out.print("Infome um número: ");
		numero = leitor.nextInt();
		
		//Laços de repetição
		int i = 0;
		while (i <= 10) {
			System.out.println(numero + " x " + i + " = " + (numero*i));
			i++;
		}
		
		i = 0;
		do {
			System.out.println(numero + " x " + i + " = " + (numero*i));
			i++;
		}while(i<=10);
		
		for(int j = 0; j <= 10; j++) {
			System.out.println(numero + " x " + j + " = " + (numero*i));
		}
		
		
	}

}
