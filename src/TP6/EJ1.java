package TP6;

import java.util.ArrayList;
import java.util.List;

public class EJ1 {

    private List<Integer> greedy(int valorAPagar, List<Integer> billetesDisponibles) {

        //Inicializo las variables y la solucion
        List<Integer> solucion = new ArrayList<Integer>();
        boolean agregado;
        int i;

        //Ciclo iterativo que arma la solucion
        while(getValor(solucion)<=valorAPagar && getValor(solucion)+getValorMin(billetesDisponibles)<=valorAPagar) {
            agregado = false;
            i=billetesDisponibles.size()-1;

            while(!agregado && i>=0){
                if(getValor(solucion)+billetesDisponibles.get(i)<=valorAPagar) {
                    solucion.add(billetesDisponibles.get(i));
                    agregado=true;
                }
                i--;
            }
        }
        return solucion;
    }

    private int getValor(List<Integer> arreglo) {
        int valor=0;
        for (int v: arreglo) {
            valor += v;
        }
        return valor;
    }

    private int getValorMin(List<Integer> arreglo) {
        int valorMin=Integer.MAX_VALUE;
        for (int v: arreglo) {
            if(v<valorMin) {
                valorMin=v;
            }
        }
        return valorMin;
    }

    public static void main(String[] args) {
        List<Integer> billetesDisponibles = new ArrayList<Integer>();
        billetesDisponibles.add(1);
        billetesDisponibles.add(5);
        billetesDisponibles.add(10);
        billetesDisponibles.add(25);
        billetesDisponibles.add(100);

        EJ1 ej1 = new EJ1();
        List<Integer>solucion = ej1.greedy(289, billetesDisponibles);
        System.out.println(solucion);

    }
}
