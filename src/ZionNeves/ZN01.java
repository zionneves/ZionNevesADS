package ZionNeves;
import java.util.Scanner;
public class ZN01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN01 -  Número positivo ou negativo");
System.out.println("***");



       
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        if (num > 0) {
            System.out.println("Positivo");
        } else if (num < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Zero");
        }
        sc.close();
    }


	}


