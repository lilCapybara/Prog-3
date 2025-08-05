package Examenes;
import TP4.*;
import TP2.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class finalJulio25 {

    private Grafo<String>mapa;



    public String getBase(){
        int costoMin=Integer.MAX_VALUE;
        String mejorCiudad = "";
        List<String>recorridoActual=new ArrayList<>();
        Iterator<String> probadas= mapa.obtenerVertices();
        String origen=probadas.next();
        return getBase(origen,recorridoActual,origen,mejorCiudad,costoMin,probadas);

    }

    private String getBase(String origen, List<String>recorridoActual, String ciudadActual, String mejorCiudad, int costoMin, Iterator<String> probadas){
        while(probadas.hasNext()){
            recorridoActual.add(ciudadActual);

            if(recorridoActual.size()== mapa.cantidadVertices()){
                if(recorridoActual.getCosto()<costoMin){
                    mejorCiudad = origen;
                    costoMin=recorridoActual.getCosto();
                }
            }else{
                Iterator<String>ciudadesVecinas = mapa.obtenerAdyacentes(ciudadActual);
                while(ciudadesVecinas.hasNext()){
                    ciudadActual = ciudadesVecinas.next();
                    getBase(origen, recorridoActual, ciudadActual, mejorCiudad, costoMin,probadas);
                    recorridoActual.remove(ciudadActual);
                }
            }
            recorridoActual.clear();
            origen = probadas.next();
        }
        return mejorCiudad;
    }

    //EJERCICIO 2
    public boolean compararArboles(Tree a1, Tree a2){
        return compararArboles(a1,a2,a1.obtenerRaiz(),a2.obtenerRaiz());
    }

    private boolean compararArboles(Tree a1, Tree a2, TreeNode n1, TreeNode n2){

        //Coinciden en estructura
        if(n1.getLeft()!=null && n2.getLeft()!=null){
            return compararArboles(a1,a2,n1.getLeft(),n2.getLeft());
        }
        if(n1.getRight()!=null && n2.getRight()!=null){
            return compararArboles(a1,a2,n1.getRight(),n2.getRight());
        }

        //Ninguno de los dos nodos tienen un hijo izquierdo o derecho
        if(n1.getLeft()==null && n2.getLeft()==null){
            return true;
        }
        if(n1.getRight()==null && n2.getRight()==null){
            return true;
        }

        //No coinciden en estructura
        if((n1.getLeft()==null && n2.getLeft()!=null)||(n1.getLeft()!=null && n2.getLeft()==null)){
            return false;
        }
        if((n1.getRight()==null && n2.getRight()!=null)||(n1.getRight()!=null && n2.getRight()==null)){
            return false;
        }

        return true;

    }

    //Otra opcion mas corta

    public boolean compararArbolesV2(Tree a1, Tree a2){
        return compararArbolesV2(a1.obtenerRaiz(),a2.obtenerRaiz());
    }

    private boolean compararArbolesV2(TreeNode n1, TreeNode n2){

        //Ambos nodos son null
        if(n1==null && n2==null){
            return true;
        }

        //Uno de los dos nodos es null, por lo tanto el otro no (no coinciden)
        if(n1==null || n2==null){
            return false;
        }

        //Ninguno de los dos es null, por lo que procedo a comparar sus hijos
        boolean izquierda=compararArbolesV2(n1.getLeft(),n2.getLeft());
        boolean derecha=compararArbolesV2(n1.getRight(),n2.getRight());

        return izquierda && derecha;
    }

    //EJERCICIO 3

        public List<Ficha> acomodarFichas(List<Ficha>fichasDisponibles){
            List<Ficha>tablero=new ArrayList<>();
            Iterator<Ficha>fichas=fichasDisponibles.iterator();
            return acomodarFichas(fichas.next(),fichas,tablero);
        }

        private List<Ficha> acomodarFichas(Ficha fichaActual, Iterator<Ficha>fichasDisponibles, List<Ficha>tablero){
            tablero.add(fichaActual);

             if(sonContiguas(tablero.get(0),tablero.get(tablero.size()-1))){    //Si la ultima y la primer ficha del tablero son contiguas, es porque el camino de fichas esta cerrado
                 return tablero;
             }else{
                 Iterator<Ficha>fichasValidas=obtenerFichasValidas(tablero,fichasDisponibles);
                 while(fichasValidas.hasNext()){
                     Ficha fichaARemover=fichaActual;
                     fichaActual=fichasValidas.next();
                     acomodarFichas(fichaActual,fichasDisponibles,tablero);
                     tablero.remove(fichaARemover);
                 }
             }
             return tablero;
        }

        private boolean sonContiguas(Ficha ficha1,Ficha ficha2){
            if ((ficha1.getCara1()==ficha2.getCara1())||){}
        }

        private Iterator<Ficha>obtenerFichasValidas(List<Ficha>yablero, Iterator<Ficha>fichasDisponibles){

        }

    //EJERCICIO 4

    /**
     * Como estrategia greedy planeo tomar la prenda de mayor peso y ponerla en el lavarropas, siempre teniendo en cuenta que no se mezcle
     * la ropa blanca con la negra
     */

    private HashMap<Integer,List<Prenda>> lavarRopa(List<Prenda>prendasALavar, int pesoMax){
        HashMap<Integer,List<Prenda>> tandas=new HashMap<>();
        List<Prenda>tandaActual=new ArrayList<>();
        Prenda prendaActual;
        int numeroDeTanda=1;
        int pesoActual=0;

        while(!prendasALavar.isEmpty()){
            while(!obtenerPrendasValidas(prendasALavar,pesoMax-pesoActual).isEmpty()) {

                List<Prenda>prendasValidas=obtenerPrendasValidas(prendasALavar,pesoMax-pesoActual);
                prendaActual = prendaMasPesada(prendasValidas);

                if ((pesoActual + prendaActual.getPeso() <= pesoMax)&&(mezclaValida(prendaActual,tandaActual))){
                    tandaActual.add(prendaActual);
                    pesoActual+=prendaActual.getPeso();
                    prendasALavar.remove(prendaActual);
                }else{
                    break;
                }
            }   //Despues de este while se supone que llene una tanda
            tandas.put(numeroDeTanda,tandaActual);
            numeroDeTanda++;
            tandaActual.clear();
            pesoActual=0;
        }
        return tandas;
    }

    private List<Prenda>obtenerPrendasValidas(List<Prenda>prendas, int pesoRestante){
        List<Prenda>prendasValidas=new ArrayList<>();
        for(Prenda p:prendas){
            if(p.getPeso()<=pesoRestante){
                prendasValidas.add(p);
            }
        }
        return prendasValidas;
    };

    private boolean mezclaValida(Prenda prenda, List<Prenda>tanda){
        boolean valido=true;
        if(prenda.getColor().equals("Blanco")){
            for(Prenda p:tanda){
                if(p.getColor().equals("Negro")){
                    valido=false;
                }
            }
        }else if(prenda.getColor().equals("Negro")){
            for(Prenda p:tanda){
                if(p.getColor().equals("Blanco")){
                    valido=false;
                }
            }
        }
        return valido;
    }

    private Prenda prendaMasPesada(List<Prenda>prendas){
        int pesoMayor=Integer.MIN_VALUE;
        Prenda prendaMayor=null;
        for(Prenda p:prendas){
            if(p.getPeso()>pesoMayor){
                pesoMayor=p.getPeso();
                prendaMayor=p;
            }
        }
        return prendaMayor;
    }
    //EJERCICIO 5

    /**
     * A) NEW: es el thread antes de aplicar el metodo Start().
     * RUNNABLE: es el thread tras aplicar el metodo Start(), estando ya listo para ejecutarse o ejecutandose.
     * DEAD o TERMINATED: es el thread tras terminarse de ejecutar el metodo Run() o tras la aparicion de una exception.
     *
     * B) Como la clase A ya hereda de la clase B, no puede heredar la clase Thread. Debido a esto, otra
     * alternativa para poder utilizar threads es que la clase A implemente la interface Runnable.
     *
     * C) FALSO. n debe representar la altura del arbol.
     *
     * D) FALSO. O(n) es la complejidad en un arbol binario de busqueda no balanceado.
     */

}
