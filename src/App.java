import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer número:");
        int num1 = scanner.nextInt();

        System.out.println("Ingrese el segundo número:");
        int num2 = scanner.nextInt();

        int suma = num1 + num2;
        System.out.println("La suma es: " + suma);

        int resta = num1 - num2;
        System.out.println("La resta es: " + resta);

        int multiplicacion = num1 * num2; 
        System.out.println("La multiplicación es: " + multiplicacion);

        if (num2 != 0) {
            double division = (double) num1 / num2;
            System.out.println("La división es: " + division);
        } else {
            System.out.println("No se puede dividir por cero.");
        }
    }
}
