package ZionNeves;
import java.util.Scanner;
public class ZN32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN32 -  Tabuada de um número \r\n"
				+ "Objetivo imprimir a tabuada de um número fornecido pelo usuário.");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite um número: ");
		        int num = sc.nextInt();
		        int i = 1;
		        do {
		            System.out.println(num + " x " + i + " = " + (num * i));
		            i++;
		        } while (i <= 10);
		        sc.close();
		    }
		

	}
	   
	


