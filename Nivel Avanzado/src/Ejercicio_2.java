
public class Ejercicio_2 {
	
	    public static void main(String[] args) {

	        final int DIS = 0; 
	        final int FLO = 1; 
	        final int JAR = 2; 
	        final int DIR = 3; 

	        String[] trabajos = {
	            "Diseñadora de moda",
	            "Florista",
	            "Jardinera",
	            "Directora de orquesta"
	        };

	        for (int tC = 0; tC < 4; tC++) {
	            if (tC == FLO || tC == JAR) continue;

	            for (int tL = 0; tL < 4; tL++) {
	                if (tL == tC) continue;
	                if (tL == FLO) continue;
	                if (tL == DIR) continue;

	                for (int tM = 0; tM < 4; tM++) {
	                    if (tM == tC || tM == tL) continue;
	                    if (tM == DIR) continue;

	                    for (int tN = 0; tN < 4; tN++) {
	                        if (tN == tC || tN == tL || tN == tM) continue;
	                        if (tN == JAR || tN == DIS) continue;

	                        if (tN == FLO) continue;


	                        System.out.println("Solución encontrada:");
	                        System.out.println(" - Clara:  " + trabajos[tC]);
	                        System.out.println(" - Luisa:  " + trabajos[tL]);
	                        System.out.println(" - María:  " + trabajos[tM]);
	                        System.out.println(" - Nélida: " + trabajos[tN]);
	                    }
	                }
	            }
	        }
	    }
	}



