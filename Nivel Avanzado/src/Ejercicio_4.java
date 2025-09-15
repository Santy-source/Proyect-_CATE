import java.util.Scanner;

public class Ejercicio_4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double num1, num2, resultado = 0;
        char operador;

        System.out.print("Ingrese el primer número: ");
        num1 = entrada.nextDouble();

        System.out.print("Ingrese el operador (+, -, *, /, ^, r): ");
        operador = entrada.next().charAt(0);

        System.out.print("Ingrese el segundo número: ");
        num2 = entrada.nextDouble();


        if (operador == '+') {
            resultado = num1 + num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '-') {
            resultado = num1 - num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '*') {
            resultado = num1 * num2;
            System.out.println("Resultado: " + resultado);
        } else if (operador == '/') {
            if (num2 != 0) {
                resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Error: División por cero.");
            }
        } else if (operador == '^') {
            resultado = Math.pow(num1, num2);
            System.out.println("Resultado: " + resultado);
        } else if (operador == 'r') {
            if (num2 != 0) {
                resultado = Math.pow(num1, 1.0 / num2);
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Error: Índice de raíz no puede ser cero.");
            }
        } else {
            System.out.println("Operador inválido.");
        }

        entrada.close();
    }
}
