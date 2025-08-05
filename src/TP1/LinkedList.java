package TP1;



public class LinkedList<T> {
    private Node<T> first;

    public LinkedList() {
        this.first = null;
    }

    public void insertFront(T info, Node<T> next) {
        Node<T> tmp = new Node<T>(info,next);
        this.first = tmp;
    }

    public T extractFront() {
        Node<T> tmp = this.first;
        first=first.getNext();
        return tmp.getInfo();
    }

    public boolean isEmpty() {
        return first.getInfo()==null;
    }

    public T get(int index) {
        // TODO
        return null;
    }

    public int size() {
        int contador=0;
        if(this.first!=null) {
            Node<T> tmp = this.first;
            while (tmp.getNext()!=null){
                tmp=tmp.getNext();
                contador++;
            }
        }
        return contador;
    }

    @Override
    public String toString() {
        if(this.first==null) {
            return "Vacio";
        }
        Node<T> tmp = this.first;
        StringBuilder lista = new StringBuilder();
        lista.append("[");
        while(tmp!=null) {
            lista.append(tmp.getInfo());
            if(tmp.getNext()!=null) {
                lista.append(" -> ");
            }
            tmp=tmp.getNext();
        }
        lista.append("]");
        return lista.toString();    //Este toString() es parte de la clase StringBuilder
    }
}
