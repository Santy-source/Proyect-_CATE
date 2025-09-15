import java.util.Scanner;

public class Ejercicio_17 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int[] array = new int[20];
		int nro;
		int posicion = 0;
		
		do {
			System.out.println("------------------------------------------------------------------");
			System.out.println(" 1-Consultar\n 2-asignar\n 3-modificar\n 4-eliminar\n 5-salir");
			System.out.print("Ingrese opcion: ");
			nro = entrada.nextInt();
			System.out.println("------------------------------------------------------------------");
		
			switch(nro) {
			
				case 1:
				
					for(int i = 0; i < array.length; i++) {
						System.out.println("Posicion n°" + i + ": " + array[i]);
					}
				
					break;
			
				case 2:
				
					System.out.print("A que posicion le asignamos un valor?: ");
					posicion = entrada.nextInt();
				
					if(posicion > 0 && posicion < array.length) {
						if(array[posicion] == 0) {
							
							System.out.print("Que valor le asignamos a la posicion " + posicion + "?: ");
							array[posicion] = entrada.nextInt();
							
						} else {
							System.out.println("La posicion ya tiene un valor asignado");
							
						}
					} else {
						System.out.println("Porfavor ingrese una posicion dentro de los limites del array");
						
					}
				
					break;
			
				case 3:
				
					
					System.out.print("A que posicion le modificamos el valor?: ");
					posicion = entrada.nextInt();
					
					if(posicion > 0 && posicion < array.length) {
						
						if(array[posicion] != 0) {
							
							System.out.print("Por que valor modificamos la posicion " + posicion + "?: ");
							array[posicion] = entrada.nextInt();
							
						} else {
							System.out.println("La posicion no tiene un valor asignado todavia");
							
						}
					} else {
						System.out.println("Porfavor ingrese una posicion dentro de los limites del array");
						
					}
					break;
				
				case 4:
				
					System.out.print("A que posicion le eliminamos el valor?: ");
					posicion = entrada.nextInt();
						
					if(posicion > 0 && posicion < array.length) {
						
						if(array[posicion] != 0) {
							array[posicion] = 0;
							
						} else {
							System.out.println("La posicion no tiene un valor asignado todavia");
							
						}
					} else {
						System.out.println("Porfavor ingrese una posicion dentro de los limites del array");
						
					}
				
					break;
				
				default:
					if(nro != 5) System.out.println("Ingresar un valor valido porfavor");
					
			}

		} while(nro != 5);
		entrada.close();
	}

}
