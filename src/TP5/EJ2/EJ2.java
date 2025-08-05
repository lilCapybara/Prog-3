package TP5.EJ2;

import java.util.ArrayList;
import java.util.List;

public class EJ2 {
    private Casilla[][] laberinto;
    Casilla entrada;
    Casilla salida;
    int costoMinimo=Integer.MAX_VALUE;

    public List<Casilla>backtacking(){
        List<Casilla>solucionActual=new ArrayList<Casilla>();
        List<Casilla>mejorSolucion=new ArrayList<Casilla>();
        return backtracking(entrada,solucionActual,mejorSolucion);
    }

    private List<Casilla>backtracking(Casilla casillaActual, List<Casilla> solucionActual,List<Casilla> mejorSolucion){
        solucionActual.add(casillaActual);
        casillaActual.setVisitada(true);
        int filaActual= casillaActual.getFilaCasilla();
        int columnaActual= casillaActual.getColumnasCasilla();

        if(casillaActual.equals(salida) && getValorRecorrido(solucionActual)<costoMinimo){
            mejorSolucion.clear();
            mejorSolucion.addAll(solucionActual);
            this.costoMinimo=getValorRecorrido(mejorSolucion);
        }else{

            if(!(getValorRecorrido(solucionActual)>getValorRecorrido(mejorSolucion))){
                if(casillaActual.isNorte() && !laberinto[filaActual-1][columnaActual].isVisitada()){
                    backtracking(laberinto[filaActual-1][columnaActual],solucionActual,mejorSolucion);
                }
                if(casillaActual.isSur() && !laberinto[filaActual+1][columnaActual].isVisitada()){
                    backtracking(laberinto[filaActual+1][columnaActual],solucionActual,mejorSolucion);
                }
                if(casillaActual.isEste() && !laberinto[filaActual][columnaActual+1].isVisitada()){
                    backtracking(laberinto[filaActual][columnaActual+1],solucionActual,mejorSolucion);
                }
                if(casillaActual.isOeste() && !laberinto[filaActual][columnaActual-1].isVisitada()){
                    backtracking(laberinto[filaActual][columnaActual-1],solucionActual,mejorSolucion);
                }
            }
        }

        solucionActual.remove(solucionActual.size()-1); //Podria utilizar en su lugar  solucionActual.removeLast()
        casillaActual.setVisitada(false);
        return mejorSolucion;
    }

    private int getValorRecorrido(List<Casilla>recorrido){
        int valorTotal=0;
        for (Casilla casillaActual : recorrido) {
            valorTotal += casillaActual.getValorCasilla();
        }
        return valorTotal;
    }
}
