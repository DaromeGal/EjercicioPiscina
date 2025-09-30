package org.example;

public class Cuenta {
    double saldo;

    public Cuenta(int saldo) {
        this.saldo = saldo;
    }

    public void ingresar(double c) {
        saldo += c;
    }

    //el método declara la excepción que puede provocar
    public void extraer(double c) throws SaldoInsuficienteException {
        if ( saldo <c)
        {
//creación y lanzamiento de la excepción
            throw new SaldoInsuficienteException("A donde vas perroflauta");
        }
        else
        {
            saldo -= c;
        }

    }

    public double getSaldo() {
        return saldo;
    }
}


