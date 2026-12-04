/*
 * Problema1.java
 * Proposito: calcular los incrementos y la magnitud (distancia) del vector
 *            entre dos puntos del plano P1(x1, y1) y P2(x2, y2).
 * Entradas: x1, y1, x2, y2 (numeros reales).
 * Salidas: cambio en x, cambio en y y distancia entre P1 y P2.
 */

// Scanner permite leer datos del teclado.
import java.util.Scanner;

// El nombre de la clase debe ser igual al del archivo.
public class Problema1 {
    public static void main(String[] args) {
        // Lector de datos de la terminal.
        Scanner lector = new Scanner(System.in);

        // Lectura del punto inicial P1.
        System.out.println("Punto inicial P1");
        System.out.print("  x1: ");
        double x1 = lector.nextDouble();
        System.out.print("  y1: ");
        double y1 = lector.nextDouble();

        // Lectura del punto final P2.
        System.out.println("Punto final P2");
        System.out.print("  x2: ");
        double x2 = lector.nextDouble();
        System.out.print("  y2: ");
        double y2 = lector.nextDouble();

        // Incrementos en cada eje: dx = x2 - x1 y dy = y2 - y1.
        double dx = x2 - x1;
        double dy = y2 - y1;

        // Teorema de Pitagoras: d = raiz de (dx^2 + dy^2).
        double d = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));

        // Resultados.
        System.out.println("Cambio en x: " + dx);
        System.out.println("Cambio en y: " + dy);
        System.out.println("Distancia entre P1 y P2: " + d);
    }
}