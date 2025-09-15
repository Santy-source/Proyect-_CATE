
public class Ejercicio_8 {

	public static void main(String[] args) {
		
		int[] array = {-2,5,8,-9,10,15,-4};
		int sumaN = 0;
		int sumaP = 0;
		
		for(int i = 0; i < array.length; i++) {
			if(array[i] > 0) sumaP += array[i];
			if(array[i] < 0) sumaN += array[i];
		}
		
		System.out.println("Suma de los positivos: " + sumaP);
		System.out.println("Suma de los negativos: " + sumaN);
	}

}
