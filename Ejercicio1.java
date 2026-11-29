/**
 *
 * @author Aslhey Damaris Carbay Zamora
 */
import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada;
        entrada = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero de la posicion " + i + ": ");
            numeros[i] = entrada.nextInt();
        }
        System.out.println("\n--- VALORES DEL ARREGLO ---");
        for (int i = 0; i < 10; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
        entrada.close();
    }
}
