import java.util.Scanner;

public class Ejercicio_1 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("ingrese el peso: ");
		int peso = entrada.nextInt();
		
		entrada.close();
		
		int pesolunar = (peso * 17) / 100;
		
		System.out.println("el peso lunar es: " + pesolunar);
	}

}
