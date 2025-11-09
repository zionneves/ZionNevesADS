package ZionNeves;
import java.util.Scanner;
public class ZN38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN38 -   Confirmar saída com 's' \r\n"
				+ "Faça um Programa que  exiba  um menu e que pergunta ao usuário se ele deseja sair, utilizando um loop do-while.");
		System.out.println("***");
		
		        Scanner sc = new Scanner(System.in);
		        char resposta;
		        do {
		            System.out.println("Menu: ...");
		            System.out.print("Deseja sair? (s/n): ");
		            resposta = sc.next().charAt(0);
		        } while (resposta != 's');
		        System.out.println("Saiu");
		        sc.close();
		    }
		

	}


