interface MyDeque<E>{
    void addFirst(E element);
    void addLast(E element);
    E removeFirst();
    E removeLast();
    E peekFirst();
    E peekLast();
    boolean isEmpty();
    int size();
}