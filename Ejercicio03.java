/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[] datos = new int[15];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = teclado.nextInt();
        }
        int mayor = 0;
        int menor = 0;
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > datos[mayor]) mayor = i;
            if (datos[i] < datos[menor]) menor = i;
        }
        System.out.println("Mayor: " + datos[mayor]);
        System.out.println("Menor: " + datos[menor]);
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == datos[mayor]) System.out.println("Posicion mayor: " + i);
            if (datos[i] == datos[menor]) System.out.println("Posicion menor: " + i);
        }
        teclado.close();
    }
}
