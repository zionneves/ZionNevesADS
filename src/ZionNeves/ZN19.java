package ZionNeves;
import java.util.Scanner;
public class ZN19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN19 -  Verificar se um número é primo. \r\n"
				+ "Use for para testar se o número tem apenas dois divisores.");
		System.out.println("***");
		
		       
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número: ");
		        int num = sc.nextInt();
		        boolean primo = num > 1;
		        for (int i = 2; i < num; i++) {
		            if (num % i == 0) {
		                primo = false;
		                break;
		            }
		        }
		        if (primo) {
		            System.out.println("Primo");
		        } else {
		            System.out.println("Não primo");
		        }
		        sc.close();
		    }
		

	}


