package TP6;

import TP4.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class EJ4 {

    private List<Integer> dijkstra(Grafo<Integer> grafo, int origen) {
        Set<Integer> vertices=grafo.obtenerListaDeVertices();
        List<Integer>distanciaAlOrigen=new ArrayList<>();
        List<Integer>solucion=new ArrayList<>();

        for(int v: vertices){
            distanciaAlOrigen.set(v, Integer.MAX_VALUE);
        }
        distanciaAlOrigen.set(origen,0);    //La distancia del origen al origen es 0

        while(!vertices.isEmpty()){

        }
        return null;
    }


}
