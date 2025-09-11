import java.util.Scanner;

public class Ejercicio_10 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese valor del prestamo: ");
		int prestamo = entrada.nextInt();
		
		System.out.print("Ingrese porcentaje de aumento por mes: ");
		int porcentaje = entrada.nextInt();
		
		System.out.print("Ingrese valor que paga al mes: ");
		int pago = entrada.nextInt();
		
		entrada.close();
		
		int interes = (prestamo * porcentaje) / 100;
		
		System.out.println("Prestamo: " + prestamo);
		System.out.println("interes: " + interes);
		System.out.println("pago: " + pago);
		
		int cont = 0;
		int años = 0;
		int meses;
		
		do {
			prestamo += interes;
			prestamo -= pago;
			cont++;
		}while(prestamo > 0);
		
		meses = cont;
		
		if(cont >= 12) {
			años = cont/12;
			meses = cont % 12;
		}
		System.out.println("Se tardaria " + años + " años y " + meses + " meses en finalizar de pagar el prestamo");
	}

}
