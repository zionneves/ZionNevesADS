package ZionNeves;
import java.util.Scanner;
public class ZN25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN25 -   Tabuada com while. \r\n"
				+ "Mostre a tabuada de um número de 1 a 10.");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número: ");
		        int num = sc.nextInt();
		        int i = 1;
		        while (i <= 10) {
		            System.out.println(num + " x " + i + " = " + (num * i));
		            i++;
		        }
		        sc.close();
		    }
		

	}


