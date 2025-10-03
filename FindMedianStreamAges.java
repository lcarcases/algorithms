import java.util.*;

/**
 * The median is the middle value of a sorted list. In the Find Median in a Stream 
 * problem you are given a stream of numbers (one number at a time) and need 
 * to find the median of the numbers at any point in time. Numbers are 
 * provided one by one in a stream (not all at once). At any given time, you need 
 * to find the median of the numbers seen so far.
 * 
 * Example of ages array:
 * [35, 22, 30, 25, 1]
 * 
 * Median of the stream at any point in time:
 * [35] = 35
 * [35, 22] = (35 + 22) / 2 = 28.5
 * [35, 22, 30] = 30
 * [35, 22, 30, 25] = (25 + 30) / 2 = 27.5
 * [35, 22, 30, 25, 1] = 25
 */

 /**
  * Solution:
  *  The strategy of using a max heap and a min heap to find 
  *  the median in a stream of numbers involves maintaining 
  *  two heaps to efficiently keep track of the middle elements as 
  *  new numbers are added. Here's a detailed explanation of this strategy:
  *
     1. Two Heaps:

        Max Heap (leftMedianSideMaxHeap): This heap stores the smaller half of the numbers.
                                          The largest number in this heap is at the root.
        Min Heap (rightMedianSideMinHeap): This heap stores the larger half of the numbers. 
                                           The smallest number in this heap is at the root.
     2. Balancing the Heaps:

        The heaps are balanced such that the max heap can have at most one more element 
        than the min heap.This ensures that the median can be easily calculated based 
        on the sizes and top elements of the heaps.

        For example, for array [35, 22, 30, 25, 1], the heaps will be balanced as follows:

        Max Heap (leftMedianSideMaxHeap) is allowed to be one element larger than the min heap.
            25           
           /  \
          1   22

         Min Heap (rightMedianSideMinHeap) is allowed to be equal in size to the max heap.

               30
              /
             35 
             
         The two heaps represent the array beafore oredered as [1, 22, 25, 30, 35]
  */

public class FindMedianStreamAges {

    PriorityQueue<Integer> leftMedianSideMaxHeap;

    PriorityQueue<Integer> rightMedianSideMinHeap;

   // Class Constructor
   public FindMedianStreamAges() {
      // Init maxHeap and minHeap
      leftMedianSideMaxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
      rightMedianSideMinHeap = new PriorityQueue<Integer>((a, b) -> a - b);
   }
    
   public void checkTestCases() {
     Integer[] ages = {35, 22, 30, 25, 1};
     Integer[] agesProcessed = new Integer[ages.length];
     // Process the ages one by one
     for(int i = 0; i < ages.length; i++) {
        // We store the ages processed so far
        agesProcessed[i] = ages[i];
        System.out.println("Para las edades: " + Arrays.toString(agesProcessed) + " la mediana es: " + findMedian(ages[i]));
     }
   }
  
  // Find the median taking in consideration the current age
  public double findMedian(Integer age) {
    double median = 0;
    Integer firstNumberRightSide;
    Integer lastNumberLeftSide;


    // Init maxHeap if both heaps are empty
    if(leftMedianSideMaxHeap.isEmpty() &&  rightMedianSideMinHeap.isEmpty()) {
             leftMedianSideMaxHeap.add(age);
             median = age;
    } else {
         // Current age is greater than top element maxHeap
         if(age > leftMedianSideMaxHeap.peek()) {
            // Add to minHeap
            rightMedianSideMinHeap.add(age);
            // Rebalance if minHeap is bigger than maxHeap
            if(rightMedianSideMinHeap.size() > leftMedianSideMaxHeap.size()) {
              firstNumberRightSide = rightMedianSideMinHeap.poll();
              leftMedianSideMaxHeap.add(firstNumberRightSide);
            }
            median = calculateMedian();
         } else {
            leftMedianSideMaxHeap.add(age);
            // Rebalance if maxHeap is bigger than minHeap in two elements
            // Note: MaxHeap can be greater than minHeap in only one element
            if(leftMedianSideMaxHeap.size() > (rightMedianSideMinHeap.size()+1)) {
              lastNumberLeftSide = leftMedianSideMaxHeap.poll();
              rightMedianSideMinHeap.add(lastNumberLeftSide);
            }
            median = calculateMedian();
         }
      }
   
     return median;
  }

  private double calculateMedian() {
       // If both heaps have the same size, the median is the average of the top elements
       if(leftMedianSideMaxHeap.size() == rightMedianSideMinHeap.size()) {
          return (leftMedianSideMaxHeap.peek() + rightMedianSideMinHeap.peek()) / 2.0;
       // In the other hand, if maxHeap is greater than minHeap, the median is the top element of maxHeap
       } else {
          return leftMedianSideMaxHeap.peek();
       }
  }
}
