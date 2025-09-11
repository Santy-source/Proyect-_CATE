import java.util.Scanner;

public class Ejercicio_18 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingrese un entero:");
		int numero = entrada.nextInt();
		
		entrada.close();
		
		
		System.out.println("El numero " + numero + " en binario es: " + Integer.toBinaryString(numero));
	}

}
