package TP2;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

    /** //Ejercicio 1
        ArrayList<Integer> arrSample = new ArrayList<>();
        arrSample.add(1);
        arrSample.add(5);
        arrSample.add(3);
        estaOrdenado(arrSample);
    **/

    /** //Ejercicio 4
        ArrayList<Integer> fibonacci=getFibonacci(9);
        System.out.println(fibonacci);
    **/

    }

    //Ejercicio 1
    public static void estaOrdenado(ArrayList<Integer> arreglo){
        if(estaOrdenado(arreglo,0)){
            System.out.println("Esta ordenado");
        }else{
            System.out.println("No esta ordenado");
        }
    }

    private static boolean estaOrdenado(ArrayList<Integer> arreglo, int index){
        if(index == arreglo.size()-1){
            return true;
        }

        if(arreglo.get(index)>arreglo.get(index+1)){
            return false;
        }

        return estaOrdenado(arreglo,index+1);
    }

    //Ejercicio 4
    public static ArrayList<Integer> getFibonacci(Integer n){
        ArrayList<Integer> arreglo = new ArrayList<>();
        return getFibonacci(arreglo,n,0);
    }

    private static ArrayList<Integer> getFibonacci(ArrayList<Integer> sucesionFibonacci, Integer n, Integer index){
        if (index==n){
            return sucesionFibonacci;
        }
        if(n==0){
            sucesionFibonacci.add(0);
            return sucesionFibonacci;
        }
        if (n==1){
            sucesionFibonacci.add(0);
            sucesionFibonacci.add(1);
            return sucesionFibonacci;
        }

        if(index<2) {
            sucesionFibonacci.add(0);
            sucesionFibonacci.add(1);
            index=2;
        }

        if(n>1 && index<n){
            sucesionFibonacci.add(sucesionFibonacci.get(index-1)+sucesionFibonacci.get(index-2));
        }
        return getFibonacci(sucesionFibonacci,n,index+1);

    }

    //Ejercicio 8
    /**El algoritmo Collection.Sort utiliza un algoritmo de ordenacion denominado TimSort, que mezcla
     * los algoritmos de ordenamiento de seleccion y mergesort.
     * El algoritmo divide la lista en partes ams pequeñas, las ordena y las une en una sola lista ordenada.
     * Los elementos que se ordenan deben implementar la interfaz comparable o se les debe proporcionar un
     * comparador externo mediante la interfaz comparator.
     */
}
