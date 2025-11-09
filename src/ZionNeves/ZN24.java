package ZionNeves;
import java.util.Scanner;
public class ZN24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN24 - Verificar se um número é positivo. \r\n"
				+ "Continue pedindo números até o usuário digitar um positivo. ");
		System.out.println("***");
		
		     
		        Scanner sc = new Scanner(System.in);
		        int num;
		        do {
		            System.out.print("Digite um número positivo: ");
		            num = sc.nextInt();
		        } while (num <= 0);
		        System.out.println("Número positivo: " + num);
		        sc.close();
		    }
		

	}


