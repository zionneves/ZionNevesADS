package ZionNeves;
import java.util.Scanner;
public class ZN39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN39 -   Validar número entre 1 e 5 \r\n"
				+ "Faça um programa que solicite ao usuário que digite um número entre 1 e 5. Caso o número informado esteja fora \r\n"
				+ "desse intervalo (menor que 1 ou maior que 5), o programa continuará pedindo um novo número até que um valor \r\n"
				+ "dentro do intervalo seja fornecido.");
		System.out.println("***");
		
		        Scanner sc = new Scanner(System.in);
		        int num;
		        do {
		            System.out.print("Digite um número entre 1 e 5: ");
		            num = sc.nextInt();
		        } while (num < 1 || num > 5);
		        System.out.println("Número válido: " + num);
		        sc.close();
		    }
		

	}


