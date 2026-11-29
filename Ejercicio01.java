/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[] valores = new int[10];
        for (int i = 0; i < valores.length; i++) {
            valores[i] = teclado.nextInt();
        }
        for (int i = 0; i < valores.length; i++) {
            System.out.println("Posicion " + i + ": " + valores[i]);
        }
        teclado.close();
    }
}
