package org.example;

public class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException() {
        super("Saldo insuficiente, muerto de hambre");
    }

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }

}
