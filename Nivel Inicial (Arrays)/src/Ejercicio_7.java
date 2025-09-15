import java.util.Scanner;

public class Ejercicio_7 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int[] numeros = new int[5];
		float suma = 0;
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.print("Ingrese numero #" + (i+1) + ": ");
			numeros[i] = entrada.nextInt();
		}
		
		entrada.close();
		
		for(int i = 0; i < numeros.length; i++) {
			suma += numeros[i];
		}
		
		float promedio = suma / numeros.length;
		
		System.out.println("El promedio es de: " + promedio);
	}

}
