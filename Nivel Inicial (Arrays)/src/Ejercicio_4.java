
public class Ejercicio_4 {

	public static void main(String[] args) {
			
		int cont = 0;
		int cont2 = 0;
		
		for(int i = 1; i <= 100; i++) {
			if(i % 3 == 0) cont++;
			
		}
		
		int[] array = new int[cont];
		
		for(int i = 1; i <= 100; i++) {
			if(i % 3 == 0) {
				array[cont2] = i;
				cont2++;
			}
			
		}
		
		for(int i = 0; i < array.length; i++) {
			System.out.println("posicion n°" + i + ": " + array[i]);
			
		}
		
	}

}
