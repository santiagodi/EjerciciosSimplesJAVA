import java.util.Scanner;

public class FrecuenciaParesImpares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int pares = 0;
        int impares = 0;

        System.out.println("Ingresa 10 números enteros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");

            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();

                if (numero % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            } else {
                System.out.println("Entrada inválida. Por favor ingresa un número entero.");
                scanner.next(); 
                i--; 
            }
        }

        System.out.println("\nCantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);

        scanner.close();
    }
}