import java.util.*;
import linkedList.*;

/*
 * Given the head of a singly linked list, reverse the linked 
 * list and return its updated head.
 * 
 * Example:
 * 
 * Original list: 6 -> 5 -> 4 -> 3 -> 2 -> 1
 * Reversed list: 1 -> 2 -> 3 -> 4 -> 5 -> 6
 * 
 * Algorithm pattern: In-place manipulation of linked list
 * 
 */

public class ReverseLinkedList {

    public void checkTestCases() {
        // Test cases
        Integer[][] input = {
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5, 6},
            {3, 2, 1},
            {10},
            {1, 2}
        };

        for (int i = 0; i < input.length; i++) {
            // Create linked list from array
            linkedList.LinkedList<Integer> list = new linkedList.LinkedList<Integer>();
            list.createFromList(input[i]);
            System.out.println("Original list: " + Arrays.toString(input[i]) + " Reversed list: " + reverseList(list));
        }
    }

    /*
     * Reverse the linked list in-place
     */
    public String reverseList(linkedList.LinkedList<Integer> linkedList) {
      // Get the head of the linked list
      LinkedListNode<Integer> current = linkedList.getHead();
      // Initialize the previous and next pointers
      LinkedListNode<Integer> prev = null;
      LinkedListNode<Integer> next = prev;
      // Traverse the linked list and reverse the pointers
      while(current != null) {
          // Save the next node
          next = current.getNext();
          // Update the current node's next pointer to point to the previous node
          current.setNext(prev);
          // The new previous node will be the current node
          prev = current;
          // The new current node will be the next node
          current = next;
      }
      // Set the new head of the linked list
      linkedList.setHead(prev);
      // Return the reversed linked list
      return linkedList.display();
    }
}