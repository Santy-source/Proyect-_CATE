
public class Ejercicio_3 {

	public static void main(String[] args) {
		
		System.out.println("numero    cuadrado    cubo");
		
		for(int i = 0; i < 11; i++) {
			
			int cuadrado = (int) Math.pow(i, 2);
			int cubo = (int) Math.pow(i, 3);
			
			System.out.println(i + "            " + cuadrado + "            " + cubo);
		}
	}

}
