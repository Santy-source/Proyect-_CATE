
public class Ejercicio_3 {
	public static void main(String[] args) {
        boolean rojo = false; 
        int soluciones = 0;

        for (int an = 0; an < 2; an++)        // anaranjado
        for (int am = 0; am < 2; am++)        // amarillo
        for (int ve = 0; ve < 2; ve++)        // verde
        for (int az = 0; az < 2; az++)        // azul
        for (int vi = 0; vi < 2; vi++) {      // violeta
            boolean anaranjado = an == 1;
            boolean amarillo   = am == 1;
            boolean verde      = ve == 1;
            boolean azul       = az == 1;
            boolean violeta    = vi == 1;

            if (!(violeta ^ azul)) continue;   
            if (!(rojo ^ amarillo)) continue;      
            if (!(azul ^ anaranjado)) continue;     
            if (violeta && amarillo) continue;      

            if (verde && azul) continue;           

            soluciones++;
            System.out.println("Solución #" + soluciones + ":");
            System.out.println(" - rojo: "        + (rojo ? "VENENO" : "no veneno"));
            System.out.println(" - anaranjado: "  + (anaranjado ? "VENENO" : "no veneno"));
            System.out.println(" - amarillo: "    + (amarillo ? "VENENO" : "no veneno"));
            System.out.println(" - verde: "       + (verde ? "VENENO" : "no veneno"));
            System.out.println(" - azul: "        + (azul ? "VENENO" : "no veneno"));
            System.out.println(" - violeta: "     + (violeta ? "VENENO" : "no veneno"));
            System.out.println();
        }

        if (soluciones == 0) System.out.println("No hay soluciones.");
    }

	}

