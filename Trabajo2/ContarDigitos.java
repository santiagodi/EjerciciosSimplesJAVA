import java.util.Scanner;

public class ContarDigitos {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            numero = Math.abs(numero);

            int digitos;

            if (numero == 0) {
                digitos = 1;
            } else {
                digitos = 0;
                while (numero > 0) {
                    numero = numero / 10;
                    digitos++;
                }
            }

            System.out.println("El número digitado tiene " + digitos + " dígitos.");
        } else {
            System.out.println("Hubo un ERROR.");
        }

        scanner.close();
    }
}