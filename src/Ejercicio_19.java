import java.util.Scanner;

public class Ejercicio_19 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingresa los Km/h: ");
		float km = entrada.nextFloat();
		
		entrada.close();
		
		float ms = km/3.6f;
		
		System.out.println("los " + km + " km/h a m/s son: " + ms);
	}

}
