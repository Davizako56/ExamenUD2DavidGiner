package org.example;
import java.util.Random;

public class SumaDescendente {

    static void main() {
        Random random = new Random();

        int azar = random.nextInt(500, 100001);
        int resultado = 0;

        System.out.println("Suma descendente del número generado: " + azar);

        String larg = Integer.toString(azar);

        for (int i = 0; i < larg.length(); i++){

            String x = larg.substring(i, larg.length());
            int y = Integer.parseInt(x);

            if (i == larg.length() - 1) {
                System.out.print(y + " = ");
                resultado += y;
            }else{
                System.out.print(y + " + ");
                resultado += y;
            }
        }

        System.out.print(resultado);

    }
}
