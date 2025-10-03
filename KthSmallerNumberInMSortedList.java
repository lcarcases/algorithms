import java.util.*;

/**
 * Given M sorted lists, each containing sorted integers in 
 * ascending order, find the K-th smallest number among all 
 * the lists combined.
 * 
 * Lists = [ {2, 6, 8}, {3, 7}, {4, 5, 9} ]
 * Kth smaller = 5
 * 
 *
 * Result = 5 (since it's the 5th smallest number)
 * 
 * Pattern algorithm: K-way merge
 */

public class KthSmallerNumberInMSortedList {

  public void checkTestCases() {
      // Init lists test cases
      Integer[][][] lists = {
                             { 
                               {2, 6, 8}, {3, 6, 10}, {5,8,11} 
                             },
                             {
                               {1,2,3}, {4,5}, {6, 7, 8, 15}, {10, 11, 12, 13}, {5, 10}
                             },
                             {
                               {},{},{}
                             },
                             {
                               {1, 1, 3, 8}, {5, 5, 7, 9}, {3, 5, 8, 12}
                             },
                             {
                               {5, 8, 9, 17}, {}, {8, 17, 23, 24}
                             }
                          };

     // Init kth smaller test cases
     int[] k = {5, 50, 7, 4, 8};
     int kthSmallerNumber;
     String listas = "";
     for(int i = 0; i < lists.length; i++) {
         listas = "";
         kthSmallerNumber = kthSmallerNumberInSortedList(lists[i], k[i]);
         for(int j = 0; j < lists[i].length; j++) {
             listas += Arrays.toString(lists[i][j]) + ", ";
         }
         System.out.println("Para las listas:" + listas + " the " + k[i] + "th smallest number is: " + kthSmallerNumber);
     }
  }


  public Integer kthSmallerNumberInSortedList(Integer[][] lists, int k) {
    Integer kthSmallerNumber = -1;
    Integer positionToExtractElements = 0;
    Integer currentListToExtract = 0;
    Integer extractedNumber;
    Integer totalLists = lists.length;
    Integer minHeapSize = 0;

    // We get the total numbers in the lists
    Integer maxNumbersToExtract = totalNumbersInLists(lists);
    PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>((a, b) -> a - b);

    // It not possible to extract kth smaller number 
    // if the total elements in the lists is less than k
    if(verifyTotalElmentsListsIsLessThanK(lists, k)) {
        return -1;
    }

    // While not checked all the numbers of all lists
    // Note: In each iteration we extract a number and move to the next list in a cycle way.
    while (minHeapSize < maxNumbersToExtract) {
      // If current list size is greater than the position to extract elements
      if((lists[currentListToExtract].length-1) >= positionToExtractElements) {
          // We extract the number from the list
          extractedNumber = lists[currentListToExtract][positionToExtractElements];
          // We add the number to the min heap
          minHeap.add(extractedNumber);
        // If we have checked all the lists
        if (currentListToExtract == (totalLists-1)) {
          // We move again to the first list
          currentListToExtract = 0;
          // We move to the next position to extract elements
          positionToExtractElements++;
        // If we have not checked all the lists
        } else {
          // We move to the next list
          currentListToExtract++;
        }
      // If current list size is less than the position to extract elements
      } else {
            // We move to the next list
            currentListToExtract++;
      }
      // We update the min heap size so far
      minHeapSize = minHeap.size();
    }

    // We extract the kth smaller number
    for(int i = 0; i < k; i++) {
       kthSmallerNumber = minHeap.poll();
    }

    // We return the kth smaller number
    return kthSmallerNumber;

  }

  /*
   * Verify if the total elements in the lists is less than k
   */
  private boolean verifyTotalElmentsListsIsLessThanK(Integer[][] lists, int k) {
       int totalElements = 0;
       for (int i = 0; i < lists.length; i++) {
          totalElements += lists[i].length;
       }

       return totalElements < k;
  }

  /*
   * Get the total numbers in the lists
   */
  private int totalNumbersInLists(Integer[][] lists) {
       int totalElements = 0;
       for (int i = 0; i < lists.length; i++) {
          totalElements += lists[i].length;
       }

       return totalElements;
  }

}