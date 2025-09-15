import java.util.Scanner;

public class Ejercicio_10 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		

		
		System.out.print("Ingrese una palabra: ");
		String palabra = entrada.next();
		
		int cont = 0;
		
		char[] vocales = palabra.toCharArray();
		
		for(int i = 0; i <vocales.length; i++) {
			if(vocales[i] == 'a') cont++;
			if(vocales[i] == 'e') cont++;
			if(vocales[i] == 'i') cont++;
			if(vocales[i] == 'o') cont++;
			if(vocales[i] == 'u') cont++;
		}
		
		entrada.close();
		
		System.out.println("Hay un total de " + cont + " vocales");
		
	}

}
