import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos términos de la serie Fibonacci deseas ver? ");

        if (scanner.hasNextInt()) {
            int N = scanner.nextInt();

            if (N <= 0) {
                System.out.println("Debes ingresar un número mayor que 0.");
            } else {
                int a = 0, b = 1;

                System.out.println("Los primeros " + N + " términos de la serie Fibonacci son:");

                for (int i = 1; i <= N; i++) {
                    System.out.print(a + " ");

                    int siguiente = a + b;
                    a = b;
                    b = siguiente;
                }

                System.out.println(); // Salto de línea final
            }
        } else {
            System.out.println("Entrada inválida. Debes ingresar un número entero.");
        }

        scanner.close();
    }
}