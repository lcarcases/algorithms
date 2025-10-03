import java.util.*;
/*
  Given an array of integers, find the maximum value of a subarray(sliding window) 
  of size k. For example, given the array [1, 2, 3, 4, 5, 6, 7, 8, 9, 10] and k = 3, 
  in the first slide (1, 2, 3), the maximum value is 3. 
  In the second slide (2, 3, 4), the maximum value is 4. 
  In the third slide (3, 4, 5), the maximum value is 5 and so on.
*/
public class FindMaximumInSlidingWindow {

  public void checkTestCases() {

     Integer[] windowsSize = {3, 3, 3, 3, 2, 4, 3, 2, 3, 6};
     Integer[][] numbersList = {
                            {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                            {10, 9, 8, 7, 6, 5, 4, 3, 2, 1},
                            {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                            {1, 5, 8, 10, 10, 10, 12, 14, 15, 19, 19, 19, 17, 14, 13, 12, 12, 12, 14, 18, 22, 26, 26, 26, 28, 29, 30},
                            {10, 6, 9, -3, 23, -1, 34, 56, 67, -1, -4, -8, -2, 9, 10, 34, 67},
                            {4, 5, 6, 1, 2, 3},
                            {9, 5, 3, 1, 6, 3},
                            {2, 4, 6, 8, 10, 12, 14, 16},
                            {-1, -1, -2, -4, -6, -7},
                            {4, 4, 4, 4, 4, 4}
                           };

     for(int i= 0; i < windowsSize.length; i++) {
        ArrayList<Integer> result = this.findMaximumInSlidingWindow(numbersList[i], windowsSize[i]);
        System.out.println("For array: " + Arrays.toString(numbersList[i]) + " and window size: " + windowsSize[i] + " maximum sliding window is: " + result.toString());
     }

  }

  private ArrayList<Integer> findMaximumInSlidingWindow(Integer[] numbers, Integer windowSize) {

    ArrayList<Integer> result = new ArrayList<Integer>();
    Integer leftPointer = 0;
    Integer rightPointer = 1;
    Integer firstElementQueue;
    ArrayDeque<Integer> queue = new ArrayDeque<Integer>();
    // Queue variable keep saving the first,second,third,etc numbers more larger found
    // at each moment. First element in this queue is going to be the largest one found
    // at any time 
    queue.addFirst(leftPointer);
    // 1. Process elements first window of elements
    for (int i = 1; i < windowSize; i++) {
       // If number in rightPointer position is less than first element queue
       if(numbers[rightPointer] <= numbers[queue.peekFirst()]) {
          // We add the number at the end of queue as nth larger number
          queue.addLast(rightPointer);
         // Otherwise means, we just find a new largest one 
       } else {
          // we clear the queue (we restart it)
          queue.clear();
          // we add to the queue the new higher number at rightPointer position
          queue.addFirst(rightPointer);
       }
       rightPointer++;
    }
    // Once we finish to process the first window interval we add to result
    // the largest number found so far.
    result.add(numbers[queue.peekFirst()]); 
    rightPointer = windowSize-1;
    // While not reach the end of numbers array
    while(rightPointer < numbers.length - 1) {
       // We move the sliding window to right in steps of one
       leftPointer++;
       rightPointer++;
       firstElementQueue = queue.peekFirst();
       // if first element of the queue if not anymore in range of current window
       // we delete it.
       if(!isInRangeFirstElementQueue(firstElementQueue, leftPointer, rightPointer)) {
          queue.removeFirst();
       }
       // If number in rightPointer position is less than first element queue
       if(numbers[rightPointer] <= numbers[queue.peekFirst()]) {
          // We add the number at the end of queue as nth larger number
          queue.addLast(rightPointer);
         // Otherwise means, we just find a new largest one  
       } else {
          // we clear the queue (we restart it)
          queue.clear();
          // we add to the queue the new higher number at rightPointer position
          queue.addFirst(rightPointer);
       }
       // We add current largest number of current interval to the result
       result.add(numbers[queue.peekFirst()]);
    }
    
    return result;

  }

   // Verify that current largest number of queue is still part of interval ([leftPointer,rightPointer])
   private Boolean isInRangeFirstElementQueue(Integer firstElementQueue, Integer leftPointer, Integer rightPointer) {
      return (leftPointer <= firstElementQueue) && (firstElementQueue <= rightPointer) ;
   }
}