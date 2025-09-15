import java.util.Scanner;

public class Ejercicio_18 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int[] array = new int[10];
		int[] copia = new int[5];
		
		int valor = array.length - 5;
		
		for(int i = 0; i < array.length; i++) {
			System.out.print("Ingrese un valor para la posicion n°" + i + ": ");
			array[i] = entrada.nextInt();
		}
		
		entrada.close();
		
		for(int i = 0; i < copia.length; i++) {
			copia[i] = array[valor];
			valor++;
		}
		System.out.println(" ");
		System.out.println("Array Original: ");
		System.out.println("---------------------------------");
		
		for(int i = 0; i < array.length; i++) {
			System.out.println("Posicion n°" + i + ": " + array[i]);
		}
		
		System.out.println("----------------------------------");
		System.out.println(" ");
		
		System.out.println("Array Copia: ");
		System.out.println("---------------------------------");
		
		for(int i = 0; i < copia.length; i++) {
			System.out.println("Posicion n°" + i + ": " + copia[i]);
		}
		
		System.out.println("----------------------------------");
	}

}
