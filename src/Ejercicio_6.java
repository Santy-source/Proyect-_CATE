
public class Ejercicio_6 {

	public static void main(String[] args) {
		long poblacion_actual = 7309784505L;
        long poblacion_creciente = 24807909L;
         
        
        for (int i = 0; i < 5; i++){
            poblacion_actual += poblacion_creciente ;
            System.out.println("La poblacion en "+ (i+1) + " años es: "+ poblacion_actual);
        }
	}

}
