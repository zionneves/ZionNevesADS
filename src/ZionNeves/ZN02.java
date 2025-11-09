package ZionNeves;
import java.util.Scanner;
public class ZN02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN02 -  Par ou Impar");
System.out.println("***");



    
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
        sc.close();
    }


	}


