import java.util.Scanner;
import java.util.Scanner;
public class MaiorMenor {

	public static void main(String[] args) {		// TODO Auto-generated method stub
		Scanner leitor = new Scanner(System.in);
		int n1, n2, n3, maior, menor;
		
		System.out.print("Digite o número 1: ");
		n1 = leitor.nextInt();
		System.out.print("Digite o número 2: ");
		n2 = leitor.nextInt();
		System.out.print("Digite o número 3: ");
		n3 = leitor.nextInt();
		
		//quem é o maior?
		if((n1 > n2) && (n1 > n3)) {
			maior = n1;
		}else if (n2 > n3) {
			maior = n2;
		}else {
			maior = n3;
		}
		
		//quem é o menor?
		
		
		
	}

}
