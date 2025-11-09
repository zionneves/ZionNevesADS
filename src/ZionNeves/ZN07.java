package ZionNeves;
import java.util.Scanner;
public class ZN07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***"); 		
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN07 -  Triângulo válido");
System.out.println("***");

       
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o lado A: ");
        int a = sc.nextInt();
        System.out.print("Digite o lado B: ");
        int b = sc.nextInt();
        System.out.print("Digite o lado C: ");
        int c = sc.nextInt();
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Triângulo válido");
        } else {
            System.out.println("Triângulo inválido");
        }
        sc.close();
    }


	}


