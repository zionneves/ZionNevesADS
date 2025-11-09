package ZionNeves;
import java.util.Scanner;
public class ZN37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN37 -   Soma até o número ser múltiplo de 10 \r\n"
				+ "Faça um Programa pede ao usuário para digitar números repetidamente até que ele insira um número múltiplo de \r\n"
				+ "10. A cada número digitado, ele é somado a uma variável chamada soma. Quando o número inserido for múltiplo de \r\n"
				+ "10, o programa encerra o loop e exibe a soma total dos números inseridos até aquele ponto.  ");
		System.out.println("***");
		
		        Scanner sc = new Scanner(System.in);
		        int soma = 0, num;
		        do {
		            System.out.print("Digite um número: ");
		            num = sc.nextInt();
		            soma += num;
		        } while (num % 10 != 0);
		        System.out.println("Soma total: " + soma);
		        sc.close();
		    }
		

	}


