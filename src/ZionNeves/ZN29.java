package ZionNeves;
import java.util.Scanner;
public class ZN29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN29 -  Contar dígitos de um número. \r\n"
				+ "Conte quantos dígitos tem um número positivo. ");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número positivo: ");
		        int num = sc.nextInt(), count = 0;
		        while (num > 0) {
		            num /= 10;
		            count++;
		        }
		        System.out.println("Dígitos: " + count);
		        sc.close();
		    }
		

	}


