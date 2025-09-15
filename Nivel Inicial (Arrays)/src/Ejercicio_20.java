import java.util.Scanner;

public class Ejercicio_20 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese la cantidad de empleados: ");
		int empleadosCant = entrada.nextInt();
		
		String[] empleados = new String[empleadosCant];
		float[] sueldos = new float[empleadosCant];
		float mayor = 0;
		float sueldoM = 0;
		String nombre = null;
		
		for(int i = 0; i < empleadosCant; i++) {
			System.out.println(" ");
			System.out.print("Ingrese nombre del empleado n°" + (i+1) + ": ");
			empleados[i] = entrada.next();
			
			System.out.print("Ingrese sueldo del empleado n°" + (i+1) + ": ");
			sueldos[i] = entrada.nextFloat();
			System.out.println(" ");
		}
		
		entrada.close();
		
		for(int i = 0; i < empleadosCant; i++) {
			if(sueldos[i] > mayor) {
				mayor = sueldos[i];
				sueldoM = sueldos[i];
				nombre = empleados[i];
			}
		}
		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("El empleado con el mayor sueldo es " + nombre + " con un sueldo de " + sueldoM);
		System.out.println("----------------------------------------------------------------------------------");
		
		
	}

}
