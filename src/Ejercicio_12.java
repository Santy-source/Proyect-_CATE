import java.util.Scanner;

public class Ejercicio_12 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print ("Ingrese año: ");
		int año = entrada.nextInt();
		
		entrada.close();
		
		if(año % 400 == 0) {
			System.out.println("El año es bisiesto");
		} else if(año % 4 == 0) {
			if(año % 100 == 0) {
				System.out.println("El año no es bisiesto");
			} else {
				System.out.println("El año es bisiesto");
			}
			
		} else {
			System.out.println("El año no es bisiesto");
		}
	}

}
