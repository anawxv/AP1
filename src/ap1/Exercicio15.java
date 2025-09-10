/**
 * 
 */
package ap1;
import java.util.Scanner;
/**
 * 
 */
public class Exercicio15 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Quantidade de dias trabalhados");
		int dias = scanner.nextInt();
		
		double valor = 8 * 25;
		double soma = valor * dias;
		
		System.out.println("Salário: " + soma);
		
		scanner.close();
	}

}
