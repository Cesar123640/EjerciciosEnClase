package Clases;
import java.util.*;

public class CondicionalIf {

    public static void condicionalIf() {
        Scanner SC = new Scanner(System.in);
        System.out.println("Ingrese el valor de X");

        int x = SC.nextInt();

        if (x % 2 == 0) {
            System.out.println("El valor es par");
        } else {
            System.out.println("El valor es impar ");
        }


    }
}
