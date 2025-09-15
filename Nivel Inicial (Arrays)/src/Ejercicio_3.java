
public class Ejercicio_3 {

	public static void main(String[] args) {
		
		int[] numeros = new int[11];
		
		for(int i = 0; i < numeros.length; i++) {
			numeros[i] = i + 4;
		}
		
		for(int i = 0; i < numeros.length; i++) {
			System.out.println((i+1) + "#: " + numeros[i]);
		}
			
	}

}
