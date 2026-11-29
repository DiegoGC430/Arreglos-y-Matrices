/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[] datos = new int[12];
        for (int i = 0; i < datos.length; i++) {
            int valor;
            do {
                valor = teclado.nextInt();
                if (valor <= 0) System.out.println("Ingrese un positivo");
            } while (valor <= 0);
            datos[i] = valor + i;
        }
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
        teclado.close();
    }
}
