import java.util.Scanner;

public class Ejercicio_15 {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese una cantidad de Segundos: ");
		int seg = entrada.nextInt();
		
		entrada.close();
		
		int hora = 0;
		int min = 0;
		
		if (seg >= 3600) {
			
			hora = seg / 3600;
			seg = seg % 3600;
		}
		
		if (seg>=60) {
			
			min = seg / 60;
			seg = seg % 60;
		}
		
		System.out.println("La hora segun los segundos son: " + hora + ":" + min + ":" + seg);
	}

}
