/**
 *
 * @author Aslhey Damaris Carbay Zamora
 */
import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada;
        entrada = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int suma = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.println("Ingrese el valor de la fila "
                        + i + " columna " + j + ": ");
                matriz[i][j] = entrada.nextInt();
            }
        }
        System.out.println("\n--- DIAGONAL PRINCIPAL ---");
        for (int i = 0; i < 4; i++) {
            System.out.println(matriz[i][i]);
            suma = suma + matriz[i][i];
        }
        System.out.println("Suma de la diagonal principal: " + suma);
        entrada.close();
    }
    
}
