/**
 * 
 */
package ap1;
import java.util.Scanner;
/**
 * 
 */
public class Exercicio16 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Quantos cigarros você fuma por dia:");
		int cigarros = scanner.nextInt();
		System.out.println("Quantos anos você fuma?");
		int anos = scanner.nextInt();
		
		int totalMinutos = cigarros * 365 * 10 * anos;
		int diasPerdidos = totalMinutos / (24 * 60);
		
		System.out.println("Você perdeu: " + diasPerdidos + " dias de vida");
		scanner.close();
	}

}
