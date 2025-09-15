import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio_14 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingrese el tamaño del vector: ");
		int tamaño = entrada.nextInt();
		
		int[] vector = new int[tamaño];
		
		for(int i = 0; i < vector.length; i++) {
			
			System.out.print("Ingrese un valor para la posicion del vector '" + i + "': ");
			int valor = entrada.nextInt();
			
			vector[i] = valor;
		}
		
		entrada.close();
		
		Arrays.sort(vector);
		
		System.out.println(" ");
		System.out.println("Array ordenado de menor a mayor: ");
		System.out.println(" ");
		
		for(int i = 0; i < vector.length; i++) {
			
			System.out.println("Posicion n°" + i + ": " + vector[i]);
		}
	}
}

