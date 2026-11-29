/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        double[] valores = new double[10];
        double total = 0;
        for (int i = 0; i < valores.length; i++) {
            valores[i] = teclado.nextDouble();
            total = total + valores[i];
        }
        System.out.println("Suma: " + total);
        System.out.println("Promedio: " + total / valores.length);
        teclado.close();
    }
}
