/**
 * Given the head of a singly linked list, and an array that represent
 * cycles, determine if the list contains a cycle.
 * 
 * Algorithm: Fast and slow pointers
 */


import linkedList.*;

public class LinkedListCycle {

   public void checkTestCases() {
      // Test cases
      Integer[][] testCases = {
                           { 2, 4, 6, 8, 10, 12 }, 
                           { 1, 3, 5, 7, 9, 11 },
                           { 0, 1, 2, 3, 4, 6 }, 
                           { 3, 4, 7, 9, 11, 17 }, 
                           { 5, 1, 4, 9, 2, 3 }
                          };
      // Any value different to -1 means that the list has a cycle in that position
      // For instance in first list, the last node (12) point to node in position 0 (2)
      int[] cycles = { 0, -1, 1, -1, 2 };
      Boolean isCycle;
      String conclusion;

      for(int i = 0; i < testCases.length; i++) {
         LinkedList<Integer> list = new LinkedList<Integer>();
         // We build a linked list from array
         list.createFromList(testCases[i]);
         // Create cycle in list, where the las node of current
         // list point to node in position i, for instance,
         // in the last list, last node (3) point to node in position
         // 2 in this case node with value 4
         if(cycles[i] != -1) {
            LinkedListNode<Integer> lastNode = list.getLastNode();
            lastNode.setNext(list.getNode(cycles[i]));
         }
         // Check if list has a cycle
         isCycle = isCycle(list);
         conclusion = isCycle ? "has a cycle" : "does not have a cycle";
         if(!isCycle) {
            System.out.println("List: " + list.display() + " " + conclusion);
         } else {
            System.out.println("List: " + displayList(testCases[i]) + " " + conclusion);
         }
      }
   }

   private String displayList(Integer[] list) {
          String result = "";
          for(int i = 0; i < list.length; i++) {
              // Print node value
              result += String.valueOf(list[i]); 
              result += " → ";
              if(i == list.length - 1) {
                  // if this is the last node, print null at the end
                  result += " null \n ";
              }
          }

          return result;
   }

   public Boolean isCycle(LinkedList<Integer> list) {
      LinkedListNode<Integer> slowPointer = list.getNode(0);
      LinkedListNode<Integer>  fastPointer = list.getNode(0);
      Boolean isCycle = false;

      while( slowPointer.getNext() != null && 
             fastPointer.getNext() != null && 
             fastPointer.getNext().getNext() != null &&
             !isCycle
           ) {

            // 1. Move fastPointer 2 steps foward
            fastPointer = fastPointer.getNext().getNext();
          
           // 2. Check if values in slow and fast pointer are equals  
           if (slowPointer.equals(fastPointer)) {
                 isCycle = true;
            }

            // 3. Move slow pointer one step forward
            slowPointer = slowPointer.getNext();
      }

      return isCycle;
   }

   
}