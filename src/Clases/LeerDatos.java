package Clases;

import java.util.Scanner;

public class LeerDatos {
    public static void leerDatos() {

        Scanner SC = new Scanner(System.in);
        System.out.println("Numero:  ");
        int num = SC.nextInt();

        System.out.println("Numero:  ");
        double num2 = SC.nextDouble();

        System.out.println("Texto:  ");
        String texto = SC.next();

        System.out.println("Entero, " + num + "Decimal" + num2 + "texto." + texto);

        SC.close();
    }
}
