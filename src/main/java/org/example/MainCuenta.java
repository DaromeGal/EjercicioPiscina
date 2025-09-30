package org.example;

public class MainCuenta {
    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(40);
        try {
            cuenta.extraer(50);
        }catch (SaldoInsuficienteException e){
            System.out.println(e.getMessage());
        }

    }
}
