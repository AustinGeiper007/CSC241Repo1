/*
package myTextGame;

public class StackLL<E> implements StackInt<E>{

    protected Node<E> head;
    protected int size;

    public StackLL() {
        size = 0;
    }

    private void addFirst(E element) {
        Node<E> newNode = new Node(element, head);
        head = newNode;
        size++;
    }

    private int size(){
        return size;
    }

    @Override
    public boolean isEmpty() {
        return (size == 0);
    }

    @Override
    public E peek() {
        return head.data;
    }

    @Override
    public E pop() {
        E tempStorageOfHeadsData = head.data;
        head = head.next;
        size = size - 1;
        return tempStorageOfHeadsData;
    }

    @Override
    public E push(E element) {
        addFirst(element);
        return element;
    }


    protected static class Node<E> {
        protected E data;
        protected Node<E> next;

        public Node(E data, Node<E> next){
            this.data = data;
            this.next = next;
        }
    }

}

 */