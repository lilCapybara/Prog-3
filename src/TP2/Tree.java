package TP2;

import java.util.ArrayList;
import java.util.List;

public class Tree {

    private TreeNode root;

    public Tree() {
        this.root = null;
    }

    public void add(Integer value) {
        if (this.root == null)
            this.root = new TreeNode(value);
        else
            this.add(this.root,value);
    }

    private void add(TreeNode nodoActual, Integer value) {
        if (nodoActual.getValue() > value) {
            if (nodoActual.getLeft() == null) {
                TreeNode temp = new TreeNode(value);
                nodoActual.setLeft(temp);
            } else {
                add(nodoActual.getLeft(),value);
            }
        } else if (nodoActual.getValue() < value) {
            if (nodoActual.getRight() == null) {
                TreeNode temp = new TreeNode(value);
                nodoActual.setRight(temp);
            } else {
                add(nodoActual.getRight(),value);
            }
        }
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public TreeNode obtenerRaiz(){
        return root;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private Integer getRoot(){
        return this.root.getValue();
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public boolean hasElem(Integer buscado){
        if (this.root == null){
            return false;
        }else{
            return this.hasElem(this.root,buscado);
        }
    }

    private boolean hasElem(TreeNode nodoActual, Integer buscado){
        if (nodoActual.getValue().equals(buscado)) {
            return true;
        }
        hasElem(nodoActual.getLeft(),buscado);
        hasElem(nodoActual.getRight(),buscado);
        //Si no encuentra el valor, nunca retornara true, por lo que llegara a la ultima linea
        return false;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private boolean isEmpty(){
        return this.root == null;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //private void insert(Integer value) {}
    //private boolean delete(int value) {}
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public int getHeight(){
        if (this.root==null){
            return 0;
        }else{
            int altura=0;
            return getHeight(this.root,altura);
        }
    }

    private int getHeight(TreeNode nodoActual, int altura){
        altura++;
        if (nodoActual.getLeft()!=null){
            getHeight(nodoActual.getLeft(),altura);
        }
        if (nodoActual.getRight()!=null){
            getHeight(nodoActual.getRight(),altura);
        }
        return altura;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void printPosOrder(){
        if (this.root == null){
            return;
        }
        printPosOrder(this.root);
    }

    private void printPosOrder(TreeNode nodoActual) {
        if (nodoActual!=null){
            printPosOrder(nodoActual.getLeft());
            printPosOrder(nodoActual.getRight());
            System.out.println(nodoActual.getValue());
        }
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void printPreOrder(){
        if (this.root == null){
            return;
        }
        printPreOrder(this.root);
    }

    private void printPreOrder(TreeNode nodoActual) {
        if (nodoActual!=null){
            System.out.println(nodoActual.getValue());
            printPosOrder(nodoActual.getLeft());
            printPosOrder(nodoActual.getRight());
        }
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void printInOrder(){
        if (this.root == null){
            return;
        }
        printInOrder(this.root);
    }

    private void printInOrder(TreeNode nodoActual) {
        if (nodoActual!=null){
            printPosOrder(nodoActual.getLeft());
            System.out.println(nodoActual.getValue());
            printPosOrder(nodoActual.getRight());
        }
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public List getLongestBranch(){
        if (this.root == null){
            return null;
        }

        List<Integer> ramaActual= new ArrayList<>();
        List<Integer> ramaMasLarga= new ArrayList<>();

        return getLongestBranch(this.root,ramaActual,ramaMasLarga);
    }

    private List<Integer> getLongestBranch(TreeNode nodoActual, List<Integer> ramaActual, List<Integer> ramaMasLarga){
        ramaActual.add(nodoActual.getValue());

        if (nodoActual.getRight()==null && nodoActual.getLeft()==null){
            if (ramaActual.size()>ramaMasLarga.size()) {
                ramaMasLarga.clear();
                ramaMasLarga.addAll(ramaActual);
            }
        }

        if (nodoActual.getLeft()!=null){
            getLongestBranch(nodoActual.getLeft(),ramaActual,ramaMasLarga);
        }

        if (nodoActual.getRight()!=null){
            getLongestBranch(nodoActual.getRight(),ramaActual,ramaMasLarga);
        }

        ramaActual.remove(ramaActual.size() - 1); //ramaActual.remove(nodoActual.getValue()); esta mal, ya que si hay elementos repetidos me puede remover cualquier ocurrencia de estos
        //Puede usarse tambien  ramaActual.removeLast();
        return ramaMasLarga;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public List<Integer> getFrontera(){
        if(this.root==null){
            return null;
        }
        List<Integer> frontera = new ArrayList<>();
        return getFrontera(this.root,frontera);
    }

    private List<Integer> getFrontera(TreeNode nodoActual,List<Integer> frontera){
        if(nodoActual.getRight()==null && nodoActual.getLeft()==null){
            frontera.add(nodoActual.getValue());
        }

        if(nodoActual.getLeft()!=null){     //Reviso rama izquierda
            getFrontera(nodoActual.getLeft(),frontera);
        }

        if(nodoActual.getRight()!=null){    //Reviso rama derecha
            getFrontera(nodoActual.getRight(),frontera);
        }

        return frontera;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public Integer getMaxElem(){
        if (this.root == null){
            return null;
        }else{
            int maxElem = Integer.MIN_VALUE;
            return getMaxElem(this.root,maxElem);
        }
    }

    private Integer getMaxElem(TreeNode nodoActual,int maxElem){
        if (nodoActual.getValue() > maxElem){   //Reviso si el valor del nodo actual es mayor que el maximo elemento
            maxElem = nodoActual.getValue();
        }

        if(nodoActual.getRight()!=null){    //Reviso rama derecha
            return getMaxElem(nodoActual.getRight(),maxElem);
        }

        if (nodoActual.getLeft()!=null){    //Reviso rama izquierda
            return getMaxElem(nodoActual.getLeft(),maxElem);
        }

        return maxElem;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private List<Integer> getElemAtLevel(int nivelBuscado){
        if (this.root == null){
            return null;
        }
        List<Integer>valores =new ArrayList<>();
        return getElemAtLevel(this.root,valores,nivelBuscado,0);
    }

    private List<Integer> getElemAtLevel(TreeNode nodoActual, List<Integer> valores, int nivelBuscado, int nivelActual){
        if (nivelActual==nivelBuscado){
            valores.add(nodoActual.getValue());
        }

        if(nodoActual.getLeft()!=null){     //Reviso rama izquierda
            return getElemAtLevel(nodoActual.getLeft(),valores,nivelBuscado,nivelActual+1);
        }

        if(nodoActual.getRight()!=null){    //Reviso rama derecha
            return getElemAtLevel(nodoActual.getRight(),valores,nivelBuscado,nivelActual+1);
        }

        return valores;
    }

}
