package ZionNeves;
import java.util.Scanner;
public class ZN26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN26 -  Número primo com while. \r\n"
				+ "Como no for, mas usando while.");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número: ");
		        int num = sc.nextInt();
		        boolean primo = num > 1;
		        int i = 2;
		        while (i < num && primo) {
		            if (num % i == 0) {
		                primo = false;
		            }
		            i++;
		        }
		        System.out.println(primo ? "Primo" : "Não primo");
		        sc.close();
		    }
		

	}


