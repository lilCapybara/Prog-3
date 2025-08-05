package TP1;

public class main {
    public static void main(String[] args) {
        Node<Integer> n4 = new Node<Integer>(4, null);
        Node<Integer> n3 = new Node<Integer>(3, n4);
        Node<Integer> n2 = new Node<Integer>(2, n3);
        Node<Integer> n1 = new Node<Integer>(1, n2);

        LinkedList<Integer> lista = new LinkedList<>();
        lista.insertFront(n1.getInfo(),n2);

        //lista.size();
        //lista.isEmpty();
        System.out.println(lista.toString());


    }
}
