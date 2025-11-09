package ZionNeves;
import java.util.Scanner;
public class ZN27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN27 -  NQuantidade de números ímpares digitados. \r\n"
				+ "Peça 10 números e conte quantos são ímpares. ");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        int count = 0, i = 0, num;
		        while (i < 10) {
		            System.out.print("Digite um número: ");
		            num = sc.nextInt();
		            if (num % 2 != 0) count++;
		            i++;
		        }
		        System.out.println("Quantidade de ímpares: " + count);
		        sc.close();
		    }
		

	}


