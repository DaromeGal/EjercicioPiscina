package org.example.Ejercicio1;

public class Piscina {
    private int nivel;
    public final int MAX_NIVEL;

    public Piscina(int max) {
        if (max < 0) {
            max = 0;
        }
        MAX_NIVEL = max;
    }

    public int getNivel() {
        return nivel;
    }

    public void vaciar(int cantidad) throws NivelPorDebajoDeCero {
       if(nivel-cantidad <0){
           throw new NivelPorDebajoDeCero("Noooo, nivel de agua negativo detectado");
       }

           nivel -= cantidad;

    }

    public void llenar(int cantidad) throws NivelPorEncimaDeMaxCapacidad {

        if(nivel+cantidad >MAX_NIVEL){
            throw new NivelPorEncimaDeMaxCapacidad("LA PISCINA ESTA INUNDANDO EL JARDIN");
        }
            nivel += cantidad;

    }
}
