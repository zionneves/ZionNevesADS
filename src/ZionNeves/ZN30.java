package ZionNeves;
import java.util.Scanner;
public class ZN30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN30 -  Menu até escolher sair. \r\n"
				+ "Exiba um menu e repita até o usuário escolher \"sair\".");
		System.out.println("***");
		
		       
		        Scanner sc = new Scanner(System.in);
		        String opcao;
		        do {
		            System.out.println("Menu: 1 - Continuar, 2 - Sair");
		            opcao = sc.next();
		        } while (!opcao.equals("2"));
		        System.out.println("Saiu");
		        sc.close();
		    }
		

	}


