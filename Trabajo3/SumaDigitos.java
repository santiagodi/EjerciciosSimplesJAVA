import java.util.Scanner;

public class SumaDigitos{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digita un número entero: ");

        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();
            numero = Math.abs(numero); 

            int suma = 0;

            while (numero > 0) {
                int digito = numero % 10;
                suma += digito;
                numero /= 10;
            }

            System.out.println("El resultado de la suma es: " + suma);
        } else {
            System.out.println("Hubo un ERROR");
        }

        scanner.close();
    }
}
