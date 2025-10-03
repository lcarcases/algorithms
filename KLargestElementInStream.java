import java.util.*;

/**
 * The K Largest Element in a Stream problem requires us to efficiently 
 * find the k-th largest element in a data stream that is continuously
 *  receiving new numbers.
 */

public class KLargestElementInStream  {

    private ArrayList<Integer> nums;
    private PriorityQueue<Integer> minHeap;
    private Integer kth;
  
    public void init(Integer k) {
         Integer kLargestElement;
         // Init Stream
         nums = new ArrayList<Integer>(Arrays.asList(3,6,9,12));
         // Init kth largest element to find 
         kth = k;
         // We create a min heap to store the k largest elements
         minHeap = new PriorityQueue<Integer>((a, b) -> a - b);
         // Fill the min heap with the k largest elements
         fillMinHeap();
         // Get the kth largest element in the stream
         kLargestElement = getkLargestElementInStream();
         System.out.println("For current array" + nums.toString() +" the actual "+k+"th largest element in stream is: " + kLargestElement);
         // Add a new number to the stream
         addNumber(15);
         // Get the kth largest element in the stream
         kLargestElement = getkLargestElementInStream();
         System.out.println("For current array" + nums.toString() +" the actual "+k+"th largest element in stream is: " + kLargestElement);
    }

    /*
     * Returns the kth largest element in the stream (Root of the min heap)
     */
    public Integer getkLargestElementInStream() {
       return minHeap.peek();
    }

    /*
     * Adds a new number to the stream
     */
    public void addNumber(Integer num) {
        // Add the number to the stream
        nums.add(num);
        // If the number is greater than the smallest element in the heap)
        if(num > minHeap.peek()) {
          // Remove the smallest element in the heap
          minHeap.poll();
          // Add the current element
          minHeap.add(num);
        }
    }

    /*
     * This method fills the min heap with the k largest elements
     */
    private void fillMinHeap() {
       for(int i = 0; i < nums.size(); i++) {
           // If size of min heap is less than k, add the element
           if(minHeap.size() < kth) {
              minHeap.add(nums.get(i));
           // If size of min heap is equal to k, we always want k elements in the heap
           } else {
              // If the current element is greater than the smallest element in the heap
              if(nums.get(i) > minHeap.peek()) {
                 // Remove the smallest element in the heap
                 minHeap.poll();
                 // Add the current element
                 minHeap.add(nums.get(i));
              }
           }
       } 
    }
}