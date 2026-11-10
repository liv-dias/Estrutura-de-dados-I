public class DNode<E> {
    private E element;
    private DNode<E> next;
    private DNode<E> prev;

    public DNode<E>(E e, DNode<E> n, DNode<E> p){
        this.element = e;
        this.next = n;
        this.prev = p;
    }

    public E getElement(){
        return element;
    }

    public DNode<E> getNext(){
        return next;
    }

    public DNode<E> getPrev(){
        return prev;
    }

    public void setElement(E e){
        this.element = e;
    }

    public void setNext(DNode<E> n){
        this.next = n;
    }

    public void setPrev(DNode<E> p){
        this.prev = p;
    }
}