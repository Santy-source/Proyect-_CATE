import java.util.Scanner;

public class Ejercicio_9 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese numero para calcular su factorial: ");
		int num = entrada.nextInt();
		
		entrada.close();
		
		num = Math.abs(num);

		int valor = 0;
		int variable = 1;
		int variable2 = 2;
		
		System.out.print(variable);
		
		for(int i = 1; i < num; i++) {
			System.out.print(" * " + (i+1));
			valor = variable * variable2;
			variable2++;
			variable = valor;
		}
		System.out.println(" = " + valor);
		System.out.println(" ");
		System.out.println("El factorial de " + num + " es: " + valor);
	}

}
