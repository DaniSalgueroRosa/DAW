import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int password = 2112;
        int attemps = 0;
        boolean isPasswordCorrect = false;
        int tries = 0;

        do {
            attemps++;
            System.out.print("Introduzca la contraseña para abrir la caja fuerte: ");
            tries = scanner.nextInt();
            if (tries == password) {
                isPasswordCorrect = true;
                System.out.println("HAS ABIERTO LA CAJA FUERTE");
            } else if (attemps == 4) {
                System.out.println("Se ha quedado sin intentos");
            }
        } while (tries != password && attemps < 4);

    }
}
