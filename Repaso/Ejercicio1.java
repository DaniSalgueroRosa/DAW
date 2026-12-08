import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        
    
    Scanner scanner = new Scanner(System.in);
   
    int num = 0;
    int suma = 0;
      
    do {
        System.out.print("Introduzca un número entero: ");
        num = scanner.nextInt();
    } while (num <0);
   
    for( int i = 0 ; i <= num ; i++){
        suma = suma + i;
    }
    System.out.println(suma);
}
}

