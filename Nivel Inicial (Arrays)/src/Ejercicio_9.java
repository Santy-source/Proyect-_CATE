
public class Ejercicio_9 {

	public static void main(String[] args) {
		
        int[] numeros = new int[100];
        int array = 0;

        for (int i = 1; i <= 100; i++) {
            int contP = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    contP++;
                }
            }

            if (contP == 2) {
                numeros[array] = i;
                array++;
            }
        }

        for (int i = 0; i < array; i++) {
            System.out.println("Numero primo N°" + (i+1) + ": " + numeros[i]);
        }
	}

}
