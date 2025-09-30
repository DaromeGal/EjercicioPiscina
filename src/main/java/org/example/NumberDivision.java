package org.example;

import java.util.Scanner;

public class NumberDivision {

    public static int division(String l1, String l2) {
        int st1 = 0, st2 = 0;
        int res = 0;
        try {
            try {
                st1 = Integer.parseInt(l1);
                st2 = Integer.parseInt(l2);

                res = st1 / st2;
                System.out.println("El resultado es: " + res);

            } catch (NumberFormatException nfe) {
                System.out.println("Numero no valido");
            }
        } catch (ArithmeticException ae) {
            System.out.println("Division entre 0");
        }

        return res;
    }

}
