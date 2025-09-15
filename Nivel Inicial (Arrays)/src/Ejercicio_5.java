
public class Ejercicio_5 {

	public static void main(String[] args) {
		int[] numeros = new int[5];
		int [] copia = new int[5];
		
		for(int i = 0; i < numeros.length; i++) {
			numeros[i] = i + 1;
			copia[i] = numeros[i];
		}
		
		System.out.println("Pasando los datos de un array a otro...");
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.println("Numero copiado " + (i+1) + ": " + copia[i]);
		}
	}	
}
