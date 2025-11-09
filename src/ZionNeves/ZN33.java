package ZionNeves;
import java.util.Scanner;
public class ZN33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN33 -  Menu com opção de sair \r\n"
				+ "Faça um programa mostrando um menu de opções. Ele fica pedindo para o usuário escolher entre duas opções \r\n"
				+ "(digitar 1 para mostrar uma mensagem ou 2 para sair) até que o usuário escolha a opção 2. O fluxo de execução é o \r\n"
				+ "seguinte: \r\n"
				+ "O programa exibe o menu com as opções: \"1 - Mensagem\" ou \"2 - Sair\". \r\n"
				+ "Se o usuário escolher 1, ele imprime a mensagem \"Você escolheu a mensagem!\". \r\n"
				+ "O programa continuará executando o menu até que o usuário escolha 2 para sair.");
		System.out.println("***");
		
		        
		        Scanner sc = new Scanner(System.in);
		        int opcao;
		        do {
		            System.out.println("1 - Mensagem, 2 - Sair");
		            opcao = sc.nextInt();
		            if (opcao == 1) {
		                System.out.println("Você escolheu a mensagem DO WILLIANS UNICEPLAC!");
		            }
		        } while (opcao != 2);
		        sc.close();
		    }
		

	}


