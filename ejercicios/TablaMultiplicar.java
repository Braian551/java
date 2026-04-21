
import java.util.Scanner;

public class TablaMultiplicar{

    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);

        System.out.println("Escribe un numero: ");
        int num = sc.nextInt(); // Lee un número entero ingresado por el usuario y lo almacena en la variable 'num'

        for (int i = 0; i < 11; i++) { // Bucle que itera desde 0 hasta 10 (inclusive) para generar la tabla de multiplicar del número ingresado
            System.out.println(num + " x " + i+ " = " + num*i); // Imprime la multiplicación del número ingresado por el valor actual de 'i' en cada iteración del bucle

            
        }


    }
}