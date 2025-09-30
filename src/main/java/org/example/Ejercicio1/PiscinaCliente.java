package org.example.Ejercicio1;

public class PiscinaCliente {

    public static void operacionesPiscina(Piscina p){


            for(int i=0;i<3;i++){

                System.out.println("Llenando...");
                try {
                    p.llenar((int) (Math.random() * 100));
                    System.out.println("El nivel despues de llenar la piscina es de: "+p.getNivel());

                }catch (NivelPorEncimaDeMaxCapacidad e){
                    System.out.println(e.getMessage());
                }
                System.out.println("Vaciando....");
                try {
                    p.vaciar((int)(Math.random()*100));
                    System.out.println("El nivel despues de vaciar la piscina es de: "+p.getNivel());

                }catch (NivelPorDebajoDeCero e){
                    System.out.println(e.getMessage());
                }
                System.out.println();
                System.out.println("FIN DE RECORRIDO "+i);
                System.out.println();
            }

    }
}
