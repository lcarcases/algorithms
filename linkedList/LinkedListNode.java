package linkedList;

// Template for linked list node class

public class LinkedListNode<T> {
    private T data;
    private LinkedListNode<T> next;
    // Constructor will be used to make a LinkedListNode type object
    public LinkedListNode(T data) {
        this.data = data;
        this.next = null;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return this.data;
    }

    public void setNext(LinkedListNode<T> next) {
        this.next = next;
    }

    public LinkedListNode<T> getNext() {
        return this.next;
    }
    
}