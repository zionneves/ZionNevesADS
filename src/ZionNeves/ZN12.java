package ZionNeves;
import java.util.Scanner;
public class ZN12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN12 -   Tabuada de um número. \r\n"
		+ "Peça um número e mostre sua tabuada de 1 a 10 com for. ");
System.out.println("***");

      
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
        sc.close();
    }


	}


