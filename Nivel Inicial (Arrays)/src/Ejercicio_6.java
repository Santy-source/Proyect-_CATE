
public class Ejercicio_6 {

	public static void main(String[] args) {
		int cont = 0;
		int[] array = new int[20];
		int num = 1;
		int suma = 0;
		
		do {
			if(num % 2 == 0) {
				array[cont] = num;
				cont++;
			}
			num++;
		}while(cont != 20);
		
		for(int i = 0; i < array.length; i++) {
			System.out.println("Posicion n°" + i + ": " + array[i]);
			suma += array[i];
		}
		
		System.out.println("La suma de todos es de: " + suma);
	}

}
