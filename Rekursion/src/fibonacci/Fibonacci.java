package fibonacci;


import java.util.Scanner;

public class Fibonacci {

    // Rekursive Methode
    public static int fibonacci(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Gib einen Monat ein: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Bitte gib einen gültigen Monat ein!");
        } else {
            int ergebnis = fibonacci(n);

            System.out.println("Nach " + n + " Monaten gibt es "
                    + ergebnis + " erwachsene Kaninchenpaare.");
        }

        scanner.close();
    }
}
