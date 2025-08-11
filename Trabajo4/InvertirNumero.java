import java.util.Scanner;

public class InvertirNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número entero: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            int numeroOriginal = numero; // Guardamos para mostrar al final
            int invertido = 0;

            numero = Math.abs(numero); // Trabajar con valor positivo

            while (numero > 0) {
                int digito = numero % 10;
                invertido = invertido * 10 + digito;
                numero /= 10;
            }

            if (numeroOriginal < 0) {
                invertido *= -1;
            }

            System.out.println("El número invertido es: " + invertido);
        } else {
            System.out.println("Entrada inválida. Debes ingresar un número entero.");
        }

        scanner.close();
    }
}
