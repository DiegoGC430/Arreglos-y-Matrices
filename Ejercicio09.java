/**
 * @author Diego Aldair Guerrero Castillo
 * Desarrollo con asistencia de IA.
 */
import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        int[][] matriz = new int[5][5];
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                matriz[fila][columna] = teclado.nextInt();
            }
        }
        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                int valor = matriz[fila][columna];
                if (valor > mayor) mayor = valor;
                if (valor < menor) menor = valor;
            }
        }
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        teclado.close();
    }
}
