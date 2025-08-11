import java.util.Scanner;

public class NumeroPrimo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese el número: ");
        
        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();

            if (numero < 2) {
                System.out.println("EL numero NO es primo");
            } else {
                boolean esPrimo = true;
                for (int i = 2; i <= Math.sqrt(numero); i++) {
                    if (numero % i == 0) {
                        esPrimo = false;
                        break;
                    }
                }

                if (esPrimo) {
                    System.out.println("El numero SI es primo");
                } else {
                    System.out.println("EL numero NO es primo");
                }
            }
        } else {
            System.out.println("El numero NO es primo, o no se reconocio");
        }

        scanner.close();
    }
}