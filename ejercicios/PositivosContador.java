
import java.util.ArrayList;
import java.util.Scanner;
//Contar cuantos positivos hay
public class PositivosContador {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5]; // Array para almacenar los 5 números ingresados
        for (int i = 0; i < numeros.length; i++) { // Bucle para solicitar los números al usuario
            System.out.println("Escribe un numero: ");
            numeros[i] = sc.nextInt(); // Almacena el número ingresado en el array
        }

        ArrayList<Integer> positivos = new ArrayList<>(); // Lista para almacenar los índices de los números positivos

        for (int i = 0; i < numeros.length; i++) { // Bucle para verificar cada número en el array
            if (numeros[i] > 0) { // Si el número es positivo, se agrega su índice a la lista 'positivos'   
                positivos.add(i); // Agrega el índice del número positivo a la lista 'positivos'
            }
        }

        System.out.println("Hay " + positivos.size() + " positivos"); // Imprime la cantidad de números positivos encontrados, utilizando el tamaño de la lista 'positivos'

    }
}
