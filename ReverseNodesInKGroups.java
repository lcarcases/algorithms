import java.util.*;
import linkedList.*;

/*
 * The task is to reverse the nodes in groups of k
 in a given linked list, where k is a positive integer,
 and at most the length of the linked list. If any 
 remaining nodes are not part of a group of k,
 they should remain in their original order.

 Algorithm pattern: In-place manipulation of linked list

 Ejemplo:
  k = 3
  Input:  1 -> 2 -> 3 -> 4 -> 5
  Output: 3 -> 2 -> 1 -> 4 -> 5
 */

public class ReverseNodesInKGroups {

  public void checkTestCases() {
        // Test cases
        Integer[][] inputs = {
                               {1, 2, 3, 4, 5, 6, 7, 8},
                               {3, 4, 5, 6, 2, 8, 7, 7},
                               {1, 2, 3, 4, 5},
                               {1, 2, 3, 4, 5, 6, 7},
                               {1}
                             };
        // Length of the groups to reverse
        List<Integer> Ks = new ArrayList<Integer>(Arrays.asList(3, 2, 1, 7, 1));
        String reversedNodesInKGroups;
        for (int i = 0; i < Ks.size(); i++) {
           // Create linked list
           linkedList.LinkedList<Integer> list = new linkedList.LinkedList<Integer>();
           list.createFromList(inputs[i]);
           reversedNodesInKGroups = reverseNodesInKGroups(list, Ks.get(i));
           System.out.println("Original list: " + Arrays.toString(inputs[i]) + " List with reversed nodes in k groups: " + reversedNodesInKGroups);
          
        }
  }

  public String reverseNodesInKGroups(linkedList.LinkedList<Integer> linkedList, int k) {
    linkedList.LinkedListNode<Integer> current = linkedList.getHead();
    linkedList.LinkedListNode<Integer> prev = null;
    linkedList.LinkedListNode<Integer> next = null;
    // The head node is assigned here only temporal just to get the first node of the next segment
    linkedList.LinkedListNode<Integer> firstNodeNextSegment = linkedList.getHead();
    linkedList.LinkedListNode<Integer> lastNodeNextSegment = null;
    Boolean newHeadSetted = false;
    Boolean firstTime = true;
    // We get the first node of the next segment
    firstNodeNextSegment = getFirstNodeNextSegment(firstNodeNextSegment,k);
    // While haven't reached the last segment
    while(firstNodeNextSegment != null || firstTime) {
        firstTime = false;
        // Last node of current reversed segment will be the current node
        linkedList.LinkedListNode<Integer> lastNodeReversedSegment = current;
        // We move forward k steps while not reaching the first node of the next segment
        // and reverse the current segment
        while(current != firstNodeNextSegment && current != null) {
          // The next node will be current one
          next = current.getNext();
          // Current next node will be the previous one
          current.setNext(prev);
          // Previous node will be the current one
          prev = current;
          // New current node will be the next one
          current = next;
        }
        // We set the new head of the linked list
        // The new head will be the last node of the first segment
        if(newHeadSetted == false) {
          newHeadSetted = true;
          linkedList.setHead(prev);
        }
        // We get the first node of the next segment
        firstNodeNextSegment = getFirstNodeNextSegment(firstNodeNextSegment,k);
        // if i couldn't reach the first node of the next segment
        if(firstNodeNextSegment == null) {
            // Last node of the last reversed segment will point to the current node
            // in the example above is .. 1 -> 4 
            lastNodeReversedSegment.setNext(current);
        } else {
            // We get the last node of the next segment
            lastNodeNextSegment = getLastNodeNextSegment(current,k);
            // Last node of the last reversed segment will point to the last node of the next segment
            lastNodeReversedSegment.setNext(lastNodeNextSegment);
        }
    }

    return linkedList.display();
    
  }

  /*
   * Get the first node of the next segment
   */
  private linkedList.LinkedListNode<Integer> getFirstNodeNextSegment(linkedList.LinkedListNode<Integer> firstNodeNextSegment, int k) {
    int totalSteps = 1;
    while(firstNodeNextSegment != null && totalSteps <= k) {
      firstNodeNextSegment = firstNodeNextSegment.getNext();
      totalSteps++;
    }
    return firstNodeNextSegment;
  }

  // Get the last node of the next segment
  private linkedList.LinkedListNode<Integer> getLastNodeNextSegment(linkedList.LinkedListNode<Integer> firstNodeCurrentSegment, int k) {
    int totalSteps = 1;
    while(firstNodeCurrentSegment != null && totalSteps < k) {
      firstNodeCurrentSegment = firstNodeCurrentSegment.getNext();
      totalSteps++;
    }
    return firstNodeCurrentSegment;
  }

}