
import java.util.Scanner;
//numero mayor de 3 ingresados
public class Mayor3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        int[] numeros = new int[3]; // Array para almacenar los 3 números ingresados

        for (int i = 0; i < numeros.length; i++) { // Bucle para solicitar los números al usuario
            System.out.println("Ingresa un numero: ");
            numeros[i] = sc.nextInt();   // Almacena el número ingresado en el array
        }

        int mayor= numeros[0]; // Inicializa la variable 'mayor' con el primer número del array

        for (int i = 0; i < numeros.length; i++) { // Bucle para comparar cada número con el valor actual de 'mayor'
            if(numeros[i] > mayor){ // Si el número actual es mayor que 'mayor', actualiza 'mayor' con este número
                mayor = numeros[i]; // Actualiza 'mayor' con el número actual

            }
        }

        System.out.println("El numero mayor es: " + mayor);


    }
}
