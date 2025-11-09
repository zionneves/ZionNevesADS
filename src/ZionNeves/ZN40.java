package ZionNeves;
import java.util.Scanner;
public class ZN40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN40 -   Ler números e mostrar o maior (até digitar negativo) \r\n"
				+ "Faça um programa que solicite ao usuário que digite números até que um número negativo seja inserido. Ele tem o \r\n"
				+ "objetivo de identificar o maior número positivo digitado durante a execução.");
		System.out.println("***");
		
		        Scanner sc = new Scanner(System.in);
		        int maior = Integer.MIN_VALUE, num;
		        do {
		            System.out.print("Digite um número (negativo para parar): ");
		            num = sc.nextInt();
		            if (num >= 0 && num > maior) {
		                maior = num;
		            }
		        } while (num >= 0);
		        if (maior != Integer.MIN_VALUE) {
		            System.out.println("Maior: " + maior);
		        } else {
		            System.out.println("Nenhum positivo digitado");
		        }
		        sc.close();
		    }
		

	}


