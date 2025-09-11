import java.util.Scanner;

public class Ejercicio_14 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		System.out.print("Ingresa una fecha (dd mm aaaa): ");
		String fecha = entrada.nextLine();

		String[] partes = fecha.split(" ");
		
		entrada.close();

		String dia = partes[0];
		String mes = partes[1];
		String anio = partes[2];

		String mesTexto = "";

		if (mes.equals("01")) {
			mesTexto = "enero";
		} else if (mes.equals("02")) {
			mesTexto = "febrero";
		} else if (mes.equals("03")) {
			mesTexto = "marzo";
		} else if (mes.equals("04")) {
			mesTexto = "abril";
		} else if (mes.equals("05")) {
			mesTexto = "mayo";
		} else if (mes.equals("06")) {
		mesTexto = "junio";
		} else if (mes.equals("07")) {
			mesTexto = "julio";
		} else if (mes.equals("08")) {
			mesTexto = "agosto";
		} else if (mes.equals("09")) {
			mesTexto = "septiembre";
		} else if (mes.equals("10")) {
			mesTexto = "octubre";
		} else if (mes.equals("11")) {
			mesTexto = "noviembre";
		} else if (mes.equals("12")) {
			mesTexto = "diciembre";
		} else {
			mesTexto = "mes inválido";
		}

		System.out.println(dia + " de " + mesTexto + " de " + anio);
	}
}
