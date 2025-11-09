package ZionNeves;
import java.util.Scanner;
public class ZN23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN23 -  Senha correta. \r\n"
				+ "Peça ao usuário uma senha até ele acertar a correta.");
		System.out.println("***");
		
		       
		        Scanner sc = new Scanner(System.in);
		        String senha;
		        do {
		            System.out.print("Digite a senha: ");
		            senha = sc.next();
		        } while (!senha.equals("1234"));
		        System.out.println("Acesso liberado");
		        sc.close();
		    }
		

	}


