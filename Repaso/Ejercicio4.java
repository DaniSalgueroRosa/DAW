import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int multiplicacion = 0;
        System.out.print("Introduzca un número y se le mostrará su tabla de multiplicar: ");
        multiplicacion = scanner.nextInt();
        for (int i = 0; i <= 10; i++){
            int resultado = multiplicacion * i;
            System.out.println(resultado);
        }

    }
}