import java.util.Scanner;

public class Ejercicio_17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        System.out.print("Ingrese valor de a: ");
        float a = entrada.nextFloat();

        System.out.print("Ingrese valor de b: ");
        float b = entrada.nextFloat();

        System.out.print("Ingrese valor de c: ");
        float c = entrada.nextFloat();

        double valorRaiz = b * b - 4 * a * c;

        if (a == 0) {
            System.out.println("No es una ecuación cuadrática.");
        } else if (valorRaiz > 0) {
        	
            double valor1 = (-b + Math.sqrt(valorRaiz)) / (2 * a);
            
            double valor2 = (-b - Math.sqrt(valorRaiz)) / (2 * a);
            
            System.out.println("El primer valor es: " + valor1);
            System.out.println("El segundo valor es: " + valor2);
            
        } else if (valorRaiz == 0) {
        	
            float x = -b / (2 * a);

            System.out.println("El uinico valor posible es: " + x);
        } else {
            System.out.println("La ecuación no tiene solucion");
        }

        entrada.close();
    }
}

