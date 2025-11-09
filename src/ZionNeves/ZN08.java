package ZionNeves;
import java.util.Scanner;
public class ZN08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN08 -  Login simples ");
System.out.println("***");

      
        Scanner sc = new Scanner(System.in);
        System.out.print("Usuário: ");
        String user = sc.next();
        System.out.print("Senha: ");
        String senha = sc.next();
        if (user.equals("uniceplac") && senha.equals("12345")) {
            System.out.println("Login bem-sucedido");
        } else {
            System.out.println("Login falhou");
        }
        sc.close();
    }


	}


