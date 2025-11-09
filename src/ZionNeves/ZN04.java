package ZionNeves;
import java.util.Scanner;
public class ZN04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN04 -  Pode votar?");
System.out.println("***");


      
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        if (idade >= 16) {
            System.out.println("Pode votar");
        } else {
            System.out.println("Não pode votar");
        }
        sc.close();
    }

	
	}


