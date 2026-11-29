/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[][] matriz = new int[4][4];
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                matriz[fila][columna] = teclado.nextInt();
            }
        }
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            System.out.println(matriz[i][i]);
            suma += matriz[i][i];
        }
        System.out.println("Suma diagonal: " + suma);
        teclado.close();
    }
}
