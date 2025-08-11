import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número entero positivo: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();

            if (numero <= 0) {
                System.out.println("El número debe ser positivo.");
            } else {
                int sumaDivisores = 0;

                for (int i = 1; i < numero; i++) {
                    if (numero % i == 0) {
                        sumaDivisores += i;
                    }
                }

                if (sumaDivisores == numero) {
                    System.out.println(numero + " es un número perfecto.");
                } else {
                    System.out.println(numero + " no es un número perfecto.");
                }
            }
        } else {
            System.out.println("Entrada inválida. Debes ingresar un número entero.");
        }

        scanner.close();
    }
}
