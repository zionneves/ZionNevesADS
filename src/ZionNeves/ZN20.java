package ZionNeves;
import java.util.Scanner;
public class ZN20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN20 - Números de Fibonacci (n termos). \r\n"
				+ "Peça n e imprima os n primeiros termos da sequência de Fibonacci.");
		System.out.println("***");
		
		      
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite n: ");
		        int n = sc.nextInt();
		        int a = 0, b = 1;
		        for (int i = 0; i < n; i++) {
		            System.out.print(a + " ");
		            int temp = a + b;
		            a = b;
		            b = temp;
		        }
		        System.out.println();
		        sc.close();
		    }
		

	}


