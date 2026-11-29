/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[] datos = new int[20];
        int pares = 0, impares = 0;
        int sumaPares = 0, sumaImpares = 0;
        for (int i = 0; i < datos.length; i++) {
            datos[i] = teclado.nextInt();
            if (datos[i] % 2 == 0) {
                pares++;
                sumaPares += datos[i];
            } else {
                impares++;
                sumaImpares += datos[i];
            }
        }
        System.out.println("Pares: " + pares + ", suma: " + sumaPares);
        System.out.println("Impares: " + impares + ", suma: " + sumaImpares);
        teclado.close();
    }
}
