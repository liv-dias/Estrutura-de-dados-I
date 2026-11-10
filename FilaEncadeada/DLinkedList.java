public class DLinkedList<E> implements MyLinkedList<E>{
    
    private DNode<E> header;
    private DNode<E> trailer;
    private int size;

    public DLinkedList(Dnode<E> header. DNode<E> trailer, size){
        header = new DNode<> (null, null, null);
        trailer = new DNode<> (null, header, null);
        header.setNext = trailer;
        size = 0;
    }

    private void addBetween(E e, DNode<E> prev, DNode<E> next){
        DNode<E> novo = new DNode <>(e, prev, next);
        next.setNext(novo);
        prev.setPrev(novo);
        size++;
    }

    
}