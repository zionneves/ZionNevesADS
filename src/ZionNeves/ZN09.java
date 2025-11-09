package ZionNeves;
import java.util.Scanner;
public class ZN09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("***");
System.out.println("aluno:Zion Neves * 0025592");
System.out.println("classe ZN09 -  Ordem crescente (três números)");
System.out.println("***");

       
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        System.out.print("Digite o terceiro número: ");
        int c = sc.nextInt();

        int menor = Math.min(a, Math.min(b, c));
        int maior = Math.max(a, Math.max(b, c));
        int meio = a + b + c - menor - maior;

        System.out.println(menor + " " + meio + " " + maior);
        sc.close();
    }


	}


