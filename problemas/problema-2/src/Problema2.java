/*
 * Problema2.java
 * Proposito: calcular el impuesto de un equipo informatico segun
 *            p (comprador estudiante acreditado) y
 *            q (equipo de catalogo educativo).
 * Entradas: precio (real >= 0), p (1 o 0), q (1 o 0).
 * Salidas: porcentaje aplicado, impuesto a pagar y total a pagar.
 */

// Scanner permite leer datos del teclado.
import java.util.Scanner;

// El nombre de la clase debe ser igual al del archivo.
public class Problema2 {
    public static void main(String[] args) {
        // Lector de datos de la terminal.
        Scanner lector = new Scanner(System.in);

        // Lectura de datos: precio y proposiciones p y q (1 = si, 0 = no).
        System.out.print("Precio del equipo: ");
        double precio = lector.nextDouble();
        System.out.print("Comprador estudiante acreditado (1 = si, 0 = no): ");
        int p = lector.nextInt();
        System.out.print("Equipo de catalogo educativo (1 = si, 0 = no): ");
        int q = lector.nextInt();

        // Validaciones: el precio no puede ser negativo y p, q solo valen 0 o 1.
        if (precio < 0) {
            System.out.println("Error: el precio no puede ser negativo.");
        } else if ((p != 0 && p != 1) || (q != 0 && q != 1)) {
            System.out.println("Error: escribe solo 1 o 0.");
        } else {
            // Se convierten p y q a valores logicos.
            boolean esEstudiante = (p == 1);
            boolean esEducativo = (q == 1);
            int porcentaje;

            // Regla 1: p AND q -> exencion total (0%).
            if (esEstudiante && esEducativo) {
                porcentaje = 0;
            // Regla 2: p XOR q (exactamente una condicion) -> 8%.
            } else if (esEstudiante ^ esEducativo) {
                porcentaje = 8;
            // Regla 3: ninguna condicion (NOT p AND NOT q) -> 16%.
            } else {
                porcentaje = 16;
            }

            // Impuesto = precio * porcentaje / 100; total = precio + impuesto.
            double impuesto = precio * porcentaje / 100;
            double total = precio + impuesto;

            // Resultados.
            System.out.println("Impuesto aplicable: " + porcentaje + "%");
            System.out.println("Impuesto a pagar: " + impuesto);
            System.out.println("Total a pagar: " + total);
        }
    }
}