import java.util.Scanner;

public class NumMultiplos {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número N: ");

        if (scanner.hasNextInt()) {
            int N = scanner.nextInt();

            if (N < 1) {
                System.out.println("N debe ser mayor o igual a 1.");
            } else {
                System.out.println("Múltiplos de 3 entre 1 y " + N + ":");
                for (int i = 1; i <= N; i++) {
                    if (i % 3 == 0) {
                        System.out.print(i + " ");
                    }
                }
                System.out.println(); 
            }
        } else {
            System.out.println("Entrada inválida. Debes ingresar un número entero.");
        }

        scanner.close();
    }
}
