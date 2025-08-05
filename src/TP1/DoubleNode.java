package TP1;

public class DoubleNode<T> {
    private Node<T> next;
    private Node<T> previous;
    private T info;

    public DoubleNode(Node<T> next, Node<T> previous, T info) {
        this.next = next;
        this.previous = previous;
        this.info = info;
    }

    public Node<T> getNext() {
        return next;
    }

    public Node<T>getPrevious(){
        return previous;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public void setPrevious(Node<T> previous) {
        this.previous = previous;
    }

}
