/**
 * 
 */
package ap1;
import java.util.Scanner;
/**
 * 
 */
public class Exercicio14 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Quantidade de dias que ele foi alugado:");
		double dias = scanner.nextDouble();
		System.out.println("Quantidade de km percorridos");
		double km = scanner.nextDouble();
		
		double dia = 90 * dias;
		double Km = 0.2 * km;
		double soma = dia + Km;
		
		System.out.println("Preço total a pagar: R$" + soma);
		
		scanner.close();
	}

}
