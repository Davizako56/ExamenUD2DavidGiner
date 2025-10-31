package org.example;
import java.util.Scanner;

public class PagaBronca {

    static void main() {
        Scanner entrada = new Scanner(System.in);

        int i = 1;
        String eleccion;
        int semana = 0;
        int puntuacion;

        do {

            eleccion = "";

            System.out.println("*** BIENVENIDO A LA APP DE BRONCAS ***");
            System.out.println();
            System.out.println("-------------------------------------------------------");
            System.out.println("Datos de la bronca " + i + ":");
            System.out.println();
            System.out.println("Selecciona la persona encargada de la bronca:");
            System.out.println("[-]. Profes");
            System.out.println("[-]. Padre");
            System.out.println("[-]. Madre");
            System.out.println("[-]. Monitor (extraescolares)");
            System.out.println("[-]. Suegra");
            System.out.println("Otros");
            System.out.println("-------------------------------------------------------");
            System.out.println("Elige una opción:");
            String opcion = entrada.next().toLowerCase();
            System.out.println();

            switch(opcion) {

                case "profes", "profe":
                    puntuacion = 50 * 10;
                    System.out.println("Puntuación de la bronca " + i + ": " + puntuacion);
                    semana += puntuacion;
                    break;

                case "padre", "madre":
                    puntuacion = 50 * 100;
                    System.out.println("Puntuación de la bronca " + i + ": " + puntuacion);
                    semana += puntuacion;
                    break;

                case "monitor":
                    puntuacion = 50 * 5;
                    System.out.println("Puntuación de la bronca " + i + ": " + puntuacion);
                    semana += puntuacion;
                    break;

                case "suegra":
                    puntuacion = 50 * 1000;
                    System.out.println("Puntuación de la bronca " + i + ": " + puntuacion);
                    semana += puntuacion;
                    break;

                default:
                    puntuacion = 50;
                    System.out.println("Puntuación de la bronca " + i + ": " + puntuacion);
                    semana += puntuacion;
                    break;

            }

            while(!eleccion.equalsIgnoreCase("s") && !eleccion.equalsIgnoreCase("n")) {
                System.out.println("¿Quieres añadir otra bronca? (S/N):");
                eleccion = entrada.next();

                if (!eleccion.equalsIgnoreCase("s") && !eleccion.equalsIgnoreCase("n")) {
                    System.out.println("ERROR: Solo se admite s o n");
                }else if (eleccion.equalsIgnoreCase("s")) {
                    i++;
                }
            }

        }while(eleccion.equalsIgnoreCase("s"));

        System.out.println("Resultados semanales:");
        System.out.println("---------------------------");
        System.out.println("Puntuación total: " + semana);
        System.out.println();

        if (semana > 100000) {
            System.out.println("ESTA SEMANA SIN PAGA.");
        }else if (semana >= 10000) {
            System.out.println("ESTA SEMANA MEDIA PAGA.");
        }else{
            System.out.println("ESTA SEMANA TE LIBRAS.");
        }

    }
}
