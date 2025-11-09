package ZionNeves;
import java.util.Scanner;
public class ZN15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN15 -    Fatorial de um número. \r\n"
				+ "Receba um número e calcule seu fatorial com for.");
		System.out.println("***");
		
		       		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número: ");
		        int num = sc.nextInt();
		        long fatorial = 1;
		        for (int i = 1; i <= num; i++) {
		            fatorial *= i;
		        }
		        System.out.println("Fatorial: " + fatorial);
		        sc.close();
		    }
		

	}


