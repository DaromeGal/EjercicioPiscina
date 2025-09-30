package org.example;

public class Excepcion7 {
    public static void generaExcepcion(int i) {
        int t;
        int num[] = {2, 4, 6};
        System.out.println("Recibiendo " + i);
        try {
            switch (i) {
                case 0:
                    t = 10 / i; //division por cero
                    break;
                case 1:
                    num[4] = 4; //genera un error
                    break;
                case 2:
                    return;
            }
        }catch (ArithmeticException e) {
            System.out.println("Dividiendo entre 0");
        }catch (ArrayIndexOutOfBoundsException ai){
            System.out.println("Error al dividir entre una posicion externa al vector");
        }
        finally {
            System.out.println("Ejecutando codigo de limpieza...");
        }
    }


    public static void main(String[] args) {
        generaExcepcion(1);
    }
}
