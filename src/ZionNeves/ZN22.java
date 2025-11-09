package ZionNeves;
import java.util.Scanner;
public class ZN22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN22 -  Soma de números até digitar zero. \r\n"
				+ "Peça números ao usuário até que ele digite 0. Mostre a soma.");
		System.out.println("***");
		
		       
		        Scanner sc = new Scanner(System.in);
		        int soma = 0, num;
		        do {
		            System.out.print("Digite um número (0 para parar): ");
		            num = sc.nextInt();
		            soma += num;
		        } while (num != 0);
		        System.out.println("Soma: " + soma);
		        sc.close();
		    }
		

	}


