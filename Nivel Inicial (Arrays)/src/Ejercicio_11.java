import java.util.Scanner;

public class Ejercicio_11 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese una palabra: ");
		String palabra = entrada.next();
		
		entrada.close();
		
		char[] array = palabra.toCharArray();
		
		
		System.out.println("Palabra ingresada: " + palabra);
		System.out.print("Palabra al reves: ");
		
		for(int i = array.length - 1; i >= 0; i--) {
			
			System.out.print(array[i]);
		}
	}
}
