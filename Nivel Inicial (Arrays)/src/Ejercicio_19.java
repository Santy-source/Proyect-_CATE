import java.util.Scanner;

public class Ejercicio_19 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese la cantidad de alumnos: ");
		int alumnosCant = entrada.nextInt();
		
		float[] alumnos = new float[alumnosCant];
		float suma = 0;
		
		for(int i = 0; i < alumnos.length; i++) {
			System.out.print("Ingrese la nota del alumno n°" + (i+1) + ": ");
			alumnos[i] = entrada.nextFloat();
			suma += alumnos[i];
		}
		
		entrada.close();
		
		float promedio = suma / alumnos.length;
		
		System.out.println(" ");
		System.out.println("El promedio es de: " + promedio);
		System.out.println(" ");
		System.out.println("Los alumnos por encima del promedio son: ");
		System.out.println(" ");
		
		for(int i = 0; i < alumnos.length; i++) {
			if(alumnos[i] >= promedio) {
				System.out.println("El alumno " + (i+1) + " con una nota de " + alumnos[i]);
			}
		}
		
		
	}

}
