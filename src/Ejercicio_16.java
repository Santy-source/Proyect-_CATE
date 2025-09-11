import java.util.Scanner;

public class Ejercicio_16 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingresa las horas: ");
		int horas = entrada.nextInt();
		
		System.out.print("Ingresa los minutos: ");
		int minutos = entrada.nextInt();
		
		System.out.print("Ingresa los segundos: ");
		int segundos = entrada.nextInt();
		
		System.out.print("Ingresa los segundos adicionales: ");
		int segAd= entrada.nextInt();
		
		entrada.close();
		
		segundos += segAd;
		
		int horasT = 0;
		int minutosT = 0;
			
		if (segundos >= 3600){
			
			horasT = segundos / 3600;
			segundos = segundos % 3600;	
		}
		if (segundos >= 60){
			
			minutosT = segundos / 60;
			segundos = segundos % 60;	
		}
		
		minutosT += minutos;
		horasT += horas;
		
		System.out.println("La hora total es: " + horasT + ":" + minutosT + ":" + segundos);
	}

}
