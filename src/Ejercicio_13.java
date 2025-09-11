import java.util.Scanner;

public class Ejercicio_13 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese un numero: ");
		int num = entrada.nextInt();
		
		entrada.close();
		
		num = Math.abs(num);
		int numOriginal = num;
		int invertido = 0;
		
        while (num != 0) {
            int digito = num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }
        
        if (numOriginal == invertido) {
            System.out.println("El número " + numOriginal + " es capicúa.");
        } else {
            System.out.println("El número " + numOriginal + " no es capicúa.");
        }
	}

}
