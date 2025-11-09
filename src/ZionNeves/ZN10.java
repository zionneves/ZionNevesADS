package ZionNeves;
import java.util.Scanner;
public class ZN10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***");
		System.out.println("aluno:Zion Neves * 0025592");
		System.out.println("classe ZN10 -  Ano bissexto");
		System.out.println("***");
		
		      
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Digite o ano: ");
		        int ano = sc.nextInt();
		        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
		            System.out.println("Ano bissexto");
		        } else {
		            System.out.println("Não é bissexto");
		        }
		        sc.close();
		    }
		

	}


