import java.util.Scanner;

public class Ejercicio_20 {

	public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la variedad de artículos: ");
        int n = entrada.nextInt();

        System.out.printf("%-10s %-10s %-12s %-12s%n", "Artículo", "Cantidad", "Precio_Unit", "Importe");

        double total = 0.0;

        for (int i = 1; i <= n; i++) {
            System.out.println("articulo N° " + i);
            
            System.out.print("Ingrese la cantidad: ");
            int cant = entrada.nextInt();
            
            System.out.print("Precio unitario: ");
            
            float precio = entrada.nextFloat();

            float importe = cant * precio;
            
            total += importe;

            System.out.printf("%-10d %-10d %-12.2f %-12.2f%n", i, cant, precio, importe);
        }
        
        entrada.close();

        System.out.println("----------------------------------------------");
        System.out.printf("%-34s %-12.2f%n", "Total a pagar:", total);
        System.out.println("----------------------------------------------");
	}

}
