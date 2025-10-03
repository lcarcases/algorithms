package linkedList;


// Template for the linked list
public class LinkedList<T> {
    public LinkedListNode<T> head;
    // constructor will be used to make a LinkedList type object
    public LinkedList() {
        this.head = null;
    }
    // insertNodeAtHead method will insert a LinkedListNode at head
    // of a linked list.
    public void insertNodeAtHead(LinkedListNode<T> node) {
        if (this.head == null) {
            this.head = node;
        } else {
            node.setNext(this.head);
            this.head = node;
        }
    }
    // createLinkedList method will create the linked list using the
    // given integer array with the help of InsertAthead method.
    public void createFromList(T[] lst) {
        for (int i = lst.length - 1; i >= 0; i--) {
            LinkedListNode<T> newNode = new LinkedListNode<T>(lst[i]);
            insertNodeAtHead(newNode);
        }
    }

    // Returns the node at the specified position(index) of the linked list
    public LinkedListNode<T> getNode(int pos){
        LinkedListNode<T> ptr = this.head;
        if (pos != -1) {
            int p = 0;
            // Check for null pointer before traversing
            while (ptr != null && p < pos) {
                ptr = ptr.getNext();
                p += 1;
            }
            // Return the node if found, or null if end of list reached
            return ptr; 
        }
        // Return null if pos is -1 (invalid position) 
        return null;    
    }

    // Returns the number of nodes in the linked list
    public int getLength()
    {
        LinkedListNode<T> temp = this.head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.getNext();
        }
        return count;
    }

    public String display() {
        LinkedListNode<T> temp = this.head;
        String result = "";
        while (temp != null) {
            // Print node value
            result += String.valueOf(temp.getData()); 
            temp = temp.getNext();
            if (temp != null) {
                result += " → ";
            } else{
                // if this is the last node, print null at the end
                result += " → null \n ";
            }
        }

        return result;
    }

    public LinkedListNode<T> getLastNode() {
        LinkedListNode<T> temp = this.head;
        while (temp.getNext() != null) {
            temp = temp.getNext();
        }
        return temp;
    }

    public LinkedListNode<T> getHead() {
        return this.head;
    }

    public void setHead(LinkedListNode<T> head) {
        this.head = head;
    }


}