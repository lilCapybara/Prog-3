package TP6.EJ2;

import java.util.ArrayList;
import java.util.List;

public class EJ2 {

    private List<Objeto> objetosDisponibles = new ArrayList<>();
    private int pesoLimite;

    public EJ2(List<Objeto> objetosDisponibles, int pesoLimite) {
        this.objetosDisponibles = objetosDisponibles;
        this.pesoLimite = pesoLimite;
    }

    private List<Objeto> greedy() {
        //Inicializo las variables a usar y la mochila vacia
        List<Objeto>mochila=new ArrayList<>();
        double pesoActual=0;
        Objeto objetoActual;

        //Inicio el ciclo que arma la solucion
        while(pesoActual<pesoLimite && !objetosDisponibles.isEmpty()){
            objetoActual=elegirMejorObjeto(objetosDisponibles);    //Elijo el mejor objeto segun valor/peso
            
            if(objetoActual.getPeso()<=pesoLimite-pesoActual){ //Si puedo meter el objeto entero en la mochila, lo agrego a la mochila
                mochila.add(objetoActual);
                pesoActual=getPesoTotal(mochila);
                objetosDisponibles.remove(objetoActual);
            }else{  //Sino puedo meter un objeto entero, uso una fraccion de el
                double x=objetoActual.getPeso()/(pesoLimite-pesoActual);    //Esto se hace de despejar objetoActual.getPeso()/x=pesoLimite-pesoActual
                Objeto objAux=new Objeto(objetoActual.getNombre(),objetoActual.getPeso()/x,objetoActual.getValor()/x);  //Creo una copia del objeto actual para no modificar el original
                mochila.add(objAux);
                pesoActual=getPesoTotal(mochila);
            }
        }
        return mochila;
    }

    private double getPesoTotal(List<Objeto>arreglo){
        double peso=0;
        for(Objeto o:arreglo){
            peso+=o.getPeso();
        }
        return peso;
    }
    
    private Objeto elegirMejorObjeto(List<Objeto> mochila){
        Objeto mejorObjeto=null;
        double pesoValorMax=Integer.MIN_VALUE;
        double pesoValorActual;
        
        for(Objeto objeto:mochila){
            pesoValorActual=objeto.getValor()/ objeto.getPeso();
            if(pesoValorActual>pesoValorMax){
                pesoValorMax=pesoValorActual;
                mejorObjeto=objeto;
            }
        }
        return mejorObjeto;
    }

    public static void main(String[] args){
        Objeto pan=new Objeto("Pan",5,3);
        Objeto agua=new Objeto("Agua",3,6);
        Objeto carne=new Objeto("Carne", 6,15);
        List<Objeto>objetosDisponibles=new ArrayList<>();
        objetosDisponibles.add(pan);
        objetosDisponibles.add(agua);
        objetosDisponibles.add(carne);

        EJ2 ej2=new EJ2(objetosDisponibles,5);

        List<Objeto>solucion = ej2.greedy();
        for(Objeto objeto:solucion){
            System.out.println(objeto.getNombre());
            System.out.println("Peso: " + objeto.getPeso());
            System.out.println("Valor: " + objeto.getValor());
        }
    }

}


