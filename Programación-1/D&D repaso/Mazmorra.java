
import java.util.Random;
import java.util.Scanner;

public class Mazmorra {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String nombreAventurero;
        System.out.print("Introduzca su nombre de aventurero: ");
        nombreAventurero = scanner.nextLine();
        Aventurero aventurero = new Aventurero(nombreAventurero, 50, 100, 20, 5);
        Enemigo enemigo = new Enemigo(20, "Francés", 150, 150);
        do {

            System.out.println("1. Atacar con arma");
            System.out.println("2. Beber poción");
            System.out.println("3. Consultar vida del enemigo, vida del aventurero y cantidad de pociones");
            int opcion = leerEntero();
            switch (opcion) {
                case 1:
                    int tirada = tirarDado20();
                    if (tirada == 20) {
                        enemigo.recibirDano(aventurero.getDanoBaseAventurero() * 2);
                        System.out.println("Golpe crítico. Has quitado " + aventurero.getDanoBaseAventurero() * 2 + " de vida");
                    } else if (tirada == 1) {
                        System.out.println("¿El ping pong no te gusta?. No has quitado daño");
                    } else {
                        aventurero.atacar(enemigo);
                        System.out.println("Has quitado " + aventurero.getDanoBaseAventurero() + " de vida");
                    }
                    break;
                case 2:
                    if (aventurero.getCantidadPociones() == 0) {
                        System.out.println("Que mala gestión quillo");
                    } else {
                        aventurero.beberPocion();

                    }
                    break;
                case 3:
                    System.out.println("___________________________________________________________");
                    System.out.println(enemigo.getVidaActualEnemigo() + " de vida tiene el enemigo");
                    System.out.println(aventurero.getVidaActualAventurero() + " tienes actualmente");
                    System.out.println(aventurero.getCantidadPociones() + " son las pociones que te quedan");
                    System.out.println("___________________________________________________________");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
            if ((opcion == 1d) && !enemigo.estaDerrotado()) {
                enemigo.atacar(aventurero);
            }
        } while (!aventurero.estaCaido() && !enemigo.estaDerrotado());
        if (enemigo.estaDerrotado()) {
            System.out.println("Has ganado");
        } else {
            System.out.println("Fin de la partida. Has muerto");
        }
    }

    private static int leerEntero() {
        int numero = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                System.out.print("Elige una opción: ");
                numero = Integer.parseInt(scanner.nextLine());
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Escribe un número entero");
            }

        }
        return numero;
    }

    private static int tirarDado20() {
        Random dado = new Random();
        return dado.nextInt(20) + 1;
    }

}
