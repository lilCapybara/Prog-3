package Examenes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class finalMarzo25 {

    //EJERCICIO 1

    /**
     * Primero ordenaria las personas segun su peso en un arreglo F, dependiendo de la cantidad N de personas,
     * iria armando subconjuntos con las personas contiguas entre si del arreglo F, minimizando asi la diferencia
     * de fuerza entre ellas, para el primer subconjunto agrego solo dos personas, y en los seiguientes voy agregando
     * personas hasta superar la fuerza del subconjunto anterior.
     */

    private HashMap<Integer,List<Persona>> armarSubconjuntos(List<Persona> personas){
        int tamanio = personas.size()/4;
        int pesoConjAnterior=Integer.MIN_VALUE;
        HashMap<Integer,List<Persona>> resultado=null;
        List<Persona>personasOrdenadas = ordenarPorFuerza(personas);

        for (int i = 0; i < 4; i++){
            List<Persona>subconjActual=new ArrayList<>();
            int pesoActual=0;
            for (int j=0; j<personasOrdenadas.size(); i++){
                if(pesoActual<pesoConjAnterior){
                    subconjActual.add(personasOrdenadas.get(0));
                    pesoActual+=personasOrdenadas.get(0).getFuerza();
                    personasOrdenadas.remove(0);
                }
            }
            resultado.put(i,subconjActual);
            pesoConjAnterior=pesoActual;
        }
        return resultado;
    }

    private Persona elegirMenorFuerza(List<Persona> personas){
        int fuerzaMenor=Integer.MAX_VALUE;
        Persona pMenor = null;
        for (Persona p : personas){
            if(p.getFuerza()<fuerzaMenor){
                fuerzaMenor=p.getFuerza();
                pMenor=p;
            }
        }
        return pMenor;
    }

    List<Persona> ordenarPorFuerza(List<Persona> personas){
        List<Persona> personasOrdenadas = new ArrayList<Persona>();
        for(int i=0;i<personas.size();i++){
            Persona pMenor = elegirMenorFuerza(personas);
            personasOrdenadas.add(pMenor);
            personas.remove(pMenor);
        }
        return personasOrdenadas;
    }

    //EJERCICIO 2

}
