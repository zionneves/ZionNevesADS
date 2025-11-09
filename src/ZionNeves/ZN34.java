package ZionNeves;
import java.util.Scanner;
public class ZN34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN34 -  Pedir senha até acertar \r\n"
				+ "Este programa Solicita ao usuário que digite uma senha. O loop do-while continua pedindo a senha até que o usuário \r\n"
				+ "digite 1111. Quando a senha correta é digitada, ele exibe \"Acesso liberado!\" e o programa termina.");
		System.out.println("***");
		
		      
		        Scanner sc = new Scanner(System.in);
		        String senha;
		        do {
		            System.out.print("Digite a senha: ");
		            senha = sc.next();
		        } while (!senha.equals("1111"));
		        System.out.println("Acesso liberado!");
		        sc.close();
		    }
		

	}


