import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio_16 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese el tamaño del vector: ");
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
		System.out.println(" ");
		System.out.println("El numero menor es el " + vector[0] + " en la posicion 0");
		System.out.println("El numero mayor es el " + vector[tamaño-1] + " en la posicion " + (tamaño-1));
		System.out.println(" ");
		
		int contMayor = 0;
		int contMenor = 0;
		int contCero = 0;

		
		for(int i = 0; i < vector.length; i++) {
			
			if(vector[i] < 0) contMenor++;
			if(vector[i] > 0) contMayor++;
			if(vector[i] == 0) contCero++;
		}
		
		System.out.println("Numeros Positivos: " + contMayor);
		System.out.println("Numeros Negativos: " + contMenor);
		System.out.println("Numeros Neutrales: " + contCero);
	}

}
