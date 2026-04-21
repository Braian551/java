
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un numero: "); //Se le pide al usuario que ingrese un número para calcular su factorial
        int num = sc.nextInt();
        int factorial = 1; //Se inicializa la variable factorial en 1, ya que el factorial de 0 es 1 y se multiplicará por los números del 1 al num
        for (int i = 1; i <= num; i++) { //Se utiliza un bucle for para iterar desde 1 hasta el número ingresado por el usuario
            factorial *=i; //En cada iteración, se multiplica el valor actual de factorial por el número i, acumulando el resultado del factorial
            
        }

        System.err.println("El factoria de " + num + " es " + factorial); //Se imprime el resultado del factorial calculado para el número ingresado por el usuario

        

    }
}
