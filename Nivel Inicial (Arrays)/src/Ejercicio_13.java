
public class Ejercicio_13 {

	public static void main(String[] args) {
		
		int[] array = new int[100];
		
		for(int i = 0; i < array.length; i++) {
			array[i] = i + 1;
		}
		
		System.out.print("Numeros pares: ");
		
		for(int i = 0; i < array.length; i++) {
			
			if(array[i] % 2 == 0) System.out.print(array[i] + " - ");
				
		}
		
		System.out.println(" ");
		System.out.print("Numeros impares: ");
		
		for(int i = 0; i < array.length; i++) {
			
			if(array[i] % 2 == 1) System.out.print(array[i] + " - ");
				
		}
	}

}
