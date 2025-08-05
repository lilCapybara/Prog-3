package TP4;

import java.util.*;

public class GrafoDirigido<T> implements Grafo<T> {

    private Map<Integer, ArrayList<Arco<T>>> vertices;   //Map<VerticeId,Lista de arcos adyacentes al vertice>

    //private List<Arco<T>> arcos;

    @Override
    public void agregarVertice(int verticeId) {
        vertices.put(verticeId, new ArrayList<>());
    }

    @Override
    public void borrarVertice(int verticeId) {
        vertices.remove(verticeId);
    }

    @Override
    public void agregarArco(int verticeId1, int verticeId2, T etiqueta) {
        if (this.vertices.containsKey(verticeId1) && this.vertices.containsKey(verticeId2)) {
            Arco<T>arco = new Arco<>(verticeId1, verticeId2, etiqueta);
            vertices.get(verticeId1).add(arco);
        }else{
            System.out.println("No existen los vertices solicitados");
        }
    }

    @Override
    public void borrarArco(int verticeId1, int verticeId2) {
        if (this.vertices.containsKey(verticeId1) && this.vertices.containsKey(verticeId2)) {
            List<Arco<T>> arcos= vertices.get(verticeId1);
            for (Arco<T> arcoActual : arcos) {
                if (arcoActual.getVerticeDestino() == verticeId2) {
                    vertices.get(verticeId1).remove(arcoActual);
                }
            }
        }else{
            System.out.println("No existen los vertices solicitados");
        }
    }

    @Override
    public boolean contieneVertice(int verticeId) {
        return vertices.containsKey(verticeId);
    }

    @Override
    public boolean existeArco(int verticeId1, int verticeId2) {
        if(vertices.containsKey(verticeId1)){
            List<Arco<T>> arcos= vertices.get(verticeId1);
            for(Arco<T> a: arcos){
                if(a.getVerticeDestino() == verticeId2){
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Arco<T> obtenerArco(int verticeId1, int verticeId2) {
        if(vertices.containsKey(verticeId1)){
            List<Arco<T>> arcos= vertices.get(verticeId1);
            for(Arco<T> a: arcos){
                if(a.getVerticeDestino() == verticeId2){
                    return a;
                }
            }
        }
        return null;
    }

    @Override
    public int cantidadVertices() {
        Iterator<Integer> vertices = this.obtenerVertices();
        int contador = 0;

        while (vertices.hasNext()) {
            vertices.next();
            contador++;
        }
        return contador;
    }

    @Override
    public int cantidadArcos() {
        Iterator<Arco<T>> arcos= this.obtenerArcos();
        int contador=0;
        while(arcos.hasNext()){
            arcos.next();
            contador++;
        }
        return contador;
    }

    //Devuelve un iterador con todos los vertices del grafo
    @Override
    public Iterator<Integer> obtenerVertices() {
        return this.vertices.keySet().iterator();
    }

    //Devuelve un iterador con todos los vertices adyacentes a un vertice
    @Override
    public Iterator<Integer> obtenerAdyacentes(int verticeId) {

        List<Integer>verticesAdyacentes = new ArrayList<>();

        for(Integer v : vertices.keySet()) {
            if(v.equals(verticeId)) {
                List<Arco<T>> arcos = vertices.get(v);  //Obtengo los arcos adyacentes al vertice

                for(Arco<T> a : arcos) {
                    verticesAdyacentes.add(a.getVerticeDestino());    //Creo una lista con los vertices adyacentes
                }
            }
        }

        return verticesAdyacentes.iterator();   //Devuelvo un iterador de los vertices adyacentes al vertice buscado
    }

    //Devuelve un iterador con todos los arcos del grafo
    @Override
    public Iterator<Arco<T>> obtenerArcos() {
        Iterator<Integer>vertices=this.obtenerVertices();   //Obtengo un iterador de todos los vertices
        List<Arco<T>> arcosTotales = new ArrayList<>(); //En esta lista guardare todos los arcos

        while(vertices.hasNext()) {
            int vActual = vertices.next();
            List<Arco<T>> arcosAdyacentes = this.vertices.get(vActual);
            arcosTotales.addAll(arcosAdyacentes);
        }

        return arcosTotales.iterator();
    }

    public Set<Integer> obtenerListaDeVertices() {
        return vertices.keySet();
    }

    public List<Arco<T>> obtenerListaDeArcos(Integer vActual) {
        return vertices.get(vActual);
    }

    //Deveuelve un iterator con los arcos que salen de un determinado vertice
    @Override
    public Iterator<Arco<T>> obtenerArcos(int verticeId) {
        List<Arco<T>>arcos = vertices.get(verticeId);
        return arcos.iterator();
    }

    public List<Integer>DFS(){
        List<Integer> visitados = new ArrayList<>();

        for (Integer v : vertices.keySet()){
            if (!visitados.contains(v)) {
                DFS(v,visitados);
            }
        }
        return visitados;
    }

    private List<Integer>DFS(Integer vertice, List<Integer> visitados){
        visitados.add(vertice);
        for (Arco<T> a : vertices.get(vertice)) {
            if (!visitados.contains(a.getVerticeDestino())) {
                DFS(a.getVerticeDestino(),visitados);
            }
        }
        return visitados;
    }

    //Aplico DFS sobre el grafo para verificar si es ciclico
    public boolean DFSesCiclico() {
        List<Integer> visitados = new ArrayList<>();
        List<Integer> enProceso = new ArrayList<>();
        for (Integer vertice : vertices.keySet()) {
            if (!visitados.contains(vertice)) {
                if(DFSrecursivoCiclico(vertice, visitados, enProceso))
                    return true;
            }
        }
        return false;
    }

    private boolean DFSrecursivoCiclico(Integer vertice, List<Integer> visitados, List<Integer> enProceso) {
        enProceso.add(vertice);
        visitados.add(vertice);

        for (Arco<T> arco : vertices.get(vertice)) {
            Integer verticeDestino = arco.getVerticeDestino();
            if (enProceso.contains(verticeDestino)) {
                return true;
            }
            if (!visitados.contains(verticeDestino)) {
                if (DFSrecursivoCiclico(verticeDestino, visitados, enProceso)) {
                    return true; // Propaga el ciclo
                }
            }
        }
        enProceso.remove(vertice); // Removemos solo cuando terminamos su exploración
        return false;
    }

    public List<Integer> BFS() {
        List<Integer> visitados = new ArrayList<>();
        Queue<Integer> verticesAExplorar = new LinkedList<>();   //Es una pila, el primer elemento en entrar es tambien el primero en salir

        for (Integer vertice : vertices.keySet()) {
            if (!visitados.contains(vertice)) {
                Bfs(vertice, verticesAExplorar, visitados);
            }
        }
        return visitados;
    }

    private void Bfs(Integer vertice, Queue<Integer> fila, List<Integer> visitados) {
        fila.add(vertice);
        visitados.add(vertice);

        while (!fila.isEmpty()) {
            Integer x = fila.poll();    //.poll() extrae el ultimo elemento de la queue y lo devuelve
            for (Arco<T> arco : vertices.get(x)) {
                Integer verticeDestino = arco.getVerticeDestino();
                if (!visitados.contains(verticeDestino)) {
                    visitados.add(verticeDestino);
                    fila.add(verticeDestino);
                }
            }
        }
    }

}


/**Metodos que sirven con la lista de arcos
 *  @Override
 *     public void agregarArco(int verticeId1, int verticeId2, T etiqueta) {
 *         Arco<T>arcoAAgregar=new Arco<T>(verticeId1, verticeId2, etiqueta);
 *         arcos.add(arcoAAgregar);
 *     }
 *
 *     @Override
 *     public void borrarArco(int verticeId1, int verticeId2) {
 *         boolean borrado=false;
 *         Iterator<Arco<T>> itArcos = obtenerArcos();
 *         while (itArcos.hasNext() && !borrado) {
 *             Arco<T> arcoActual = itArcos.next();
 *             if (arcoActual.getVerticeOrigen() == verticeId1 && arcoActual.getVerticeDestino() == verticeId2) {
 *                 arcos.remove(arcoActual);
 *                 borrado=true;
 *             }
 *         }
 *     }
 *
 *     @Override
 *     public boolean contieneVertice(int verticeId) {
 *         Iterator<Arco<T>> itArcos = obtenerArcos();
 *         while (itArcos.hasNext()) {
 *             Arco<T> arcoActual = itArcos.next();
 *             if (arcoActual.getVerticeOrigen() == verticeId || arcoActual.getVerticeDestino() == verticeId) {
 *                 return true;
 *             }
 *         }
 *         return false;
 *     }
 *
 *     @Override
 *     public boolean existeArco(int verticeId1, int verticeId2) {
 *         Iterator<Arco<T>> itArcos = obtenerArcos();
 *         while (itArcos.hasNext()) {
 *             Arco<T> arcoActual = itArcos.next();
 *             if (arcoActual.getVerticeOrigen() == verticeId1 && arcoActual.getVerticeDestino() == verticeId2) {
 *                 return true;
 *             }
 *         }
 *         return false;
 *     }
 *
 *     @Override
 *     public Arco<T> obtenerArco(int verticeId1, int verticeId2) {
 *         if(this.existeArco(verticeId1,verticeId2)){
 *             Iterator<Arco<T>> itArcos = obtenerArcos();
 *             while (itArcos.hasNext()) {
 *                 Arco<T> arcoActual = itArcos.next();
 *                 if (arcoActual.getVerticeOrigen() == verticeId1 && arcoActual.getVerticeDestino() == verticeId2) {
 *                     return arcoActual;
 *                 }
 *             }
 *         }
 *
 *     }
 *
 *     //Devuelve un iterador con todos los arcos del grafo
 *     @Override
 *     public Iterator<Arco<T>> obtenerArcos() {
 *         return arcos.iterator();
 *     }
 *
 *     //Deveuelve un iterator con los arcos que salen de un determinado vertice
 *     @Override
 *     public Iterator<Arco<T>> obtenerArcos(int verticeId) {
 *         Iterator<Arco<T>> arcosTotales = arcos.iterator();
 *         List<Arco<T>>arcosADevolver= new ArrayList<Arco<T>>();
 *         while (arcosTotales.hasNext()) {
 *             Arco<T> arcoActual = arcosTotales.next();
 *             if (arcoActual.getVerticeOrigen() == verticeId){
 *                 arcosADevolver.add(arcoActual);
 *             }
 *         }
 *         return arcosADevolver.iterator();
 *     }
 */