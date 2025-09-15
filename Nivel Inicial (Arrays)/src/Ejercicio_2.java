
public class Ejercicio_2 {

	public static void main(String[] args) {
		
		int[] array = new int[11];
		
		for(int i = 0; i < array.length; i++) {
			array[i] = i + 4;
		}
		
		for(int i = 0; i < array.length; i++) {
			System.out.println("Posicion n°" + i + ": " + array[i]);
		}
	}

}
