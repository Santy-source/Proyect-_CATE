import java.util.Scanner;

public class Ejercicio_12 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese una palabra: ");
		String palabra = entrada.next();
		
		char[] caracteres = palabra.toCharArray();
		char[] reves = new char[palabra.length()];
		
		entrada.close();
		
		int longitud = palabra.length() - 1;
		
		int cont = 0;
		
		for(int i = 0; i < caracteres.length; i++) {
			reves[i] = caracteres[longitud];
			longitud--;
		}
		
		for(int i = 0; i < caracteres.length; i++) {
			if(reves[i] == caracteres[i]) cont++;
		}
		System.out.println(" ");
		System.out.print("La palabra al reves seria: ");
		for(int i = 0; i < caracteres.length; i++) {
			System.out.print(reves[i]);
		}

		System.out.println(" ");
		if(cont == caracteres.length) {
			System.out.println("La palabra es palindronomo");
		} else {
			System.out.println("La palabra no es palindronomo");
		}
	}

}
