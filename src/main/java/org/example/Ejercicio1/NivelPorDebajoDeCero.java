package org.example.Ejercicio1;

public class NivelPorDebajoDeCero extends RuntimeException {
    public NivelPorDebajoDeCero(String mensaje) {
        super("El nivel no puede ser menor que cero, burro");
    }
}
