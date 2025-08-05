package TP5;
import TP4.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EJ1 {
    GrafoDirigido<Integer> edificio;
    int entrada;
    int salida;

    public List<Integer>backtracking(){
        List<Integer> solucion = new ArrayList<Integer>();
        List<Integer> mejorSolucion = new ArrayList<Integer>();
        List<Integer> visitados = new ArrayList<Integer>();

        return backtracking(entrada,solucion,mejorSolucion,visitados);
    }

    private List<Integer>backtracking(Integer sala, List<Integer>solucionActual, List<Integer>mejorSolucion,List<Integer> visitados){

        visitados.add(sala);

        if(sala==this.salida && solucionActual.size()>mejorSolucion.size()){
            mejorSolucion.clear(); //Si hago mejorSolucion=solucionActual, se modificara la mejor solucion a medida que modifique la solucion actual
            mejorSolucion.addAll(solucionActual);
        }else{
            List<Arco<Integer>>puertas= edificio.obtenerListaDeArcos(sala);

            for(Arco<Integer> puertaActual:puertas){
                int salaSiguiente=puertaActual.getVerticeDestino();
                if(!visitados.contains(salaSiguiente)){
                    solucionActual.add(salaSiguiente);
                    backtracking(salaSiguiente, solucionActual, mejorSolucion,visitados);
                    solucionActual.remove(solucionActual.size() - 1);

                    //solucionActual.remove(salaSiguiente); puede usarse, pero con el uso de arriba me garantizo que se elimina el ultimo elemento del arreglo
                }
            }
        }
        visitados.remove(sala);

        return mejorSolucion;
    }

}
