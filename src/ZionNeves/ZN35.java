package ZionNeves;
import java.util.Scanner;
public class ZN35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN35 -   Número positivo obrigatório \r\n"
				+ "Faça um programa que solicite ao usuário que digite um número positivo. O processo ocorre dentro de um laço do\r\n"
				+ "while, o que significa que o programa continuará pedindo a entrada até que o usuário digite um número maior que \r\n"
				+ "zero.");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        int num;
		        do {
		            System.out.print("Digite um número positivo: ");
		            num = sc.nextInt();
		        } while (num <= 0);
		        System.out.println("Número aceito: " + num);
		        sc.close();
		    }
		

	}


