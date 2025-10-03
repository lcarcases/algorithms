import java.util.*;

/*
 * You are given a sorted integer array, nums, and an integer, target. 
 * The array may have been rotated by an arbitrary number. 
 * Your task is to find and return the index of target in this array. 
 * If target does not exist, return -1.
 * 
 * Ejemp: 
 * 
 * Original: 1->10->20->47->59->63->75->88->99->107->120->133->155->162->176->188->199->200->210->222
 * 
 * Rotated: 176->188->199->200->210->222->1->10->20->47->59->63->75->88->99->107->120->133->155->162
 * 
 * Target: 47
 * Position: 9
 * 
 * Pattern: Modified binary search
 */

public class SearchInRotatedSortedArray {

    public void checkTestCases() {
          // Rotated sorted arrays
          Integer[][] inputs = {
                                {5, 6, 7, 1, 2, 3, 4},
                                {40, 50, 60, 10, 20, 30},
                                {47, 58, 69, 72, 83, 94, 12, 24, 35},
                                {77, 82, 99, 105, 5, 13, 28, 41, 56, 63},
                                {48, 52, 57, 62, 68, 72, 5, 7, 12, 17, 21, 28, 33, 37, 41}
                               };

          // Targets
         Integer[] targets = {1, 100, 12, 56, 5};

         for(int i = 0; i < inputs.length; i++) {
             Integer position = search(inputs[i], targets[i]);
             if(position != -1) {
                 System.out.println("For array: " + Arrays.toString(inputs[i]) + " the target: " + targets[i] + " was found at position: " + position);
             } else {
                 System.out.println("For array: " + Arrays.toString(inputs[i]) + " the target: " + targets[i] +" was not found");
             }
         }
    }

    /*
     * Search for the target in the rotated sorted array
     */
    private Integer search(Integer[] nums, Integer target) {
        // We initialize the pointers
        Integer leftPointer = 0;
        Integer rightPointer = nums.length - 1;
        Integer middlePointer = (leftPointer + rightPointer) / 2;

        // We iterate until the pointers meet
        while (leftPointer <= rightPointer) {
          // If the middle pointer is the target we return it
          if(nums[middlePointer] == target) {
             return middlePointer;
          } else {
            // If second half of interval is ordered
            if(secondHalfIsOrdered(nums, leftPointer, rightPointer)) {
                 // If the target is in the second half of the interval
                 if(target >= nums[middlePointer] && target <= nums[rightPointer]) {
                     // We move the left pointer to the right of middle pointer
                     leftPointer = middlePointer + 1;
                     // We calculate the new middle pointer
                     middlePointer = (leftPointer + rightPointer) / 2;
                 } else {
                     // We move the right pointer to the left of the middle pointer
                     rightPointer = middlePointer - 1;
                     // We calculate the new middle pointer
                     middlePointer = (leftPointer + rightPointer) / 2;
                 }
            // Second half of interval is not ordered (we are in rotated part)
            } else {
                 // If the target is in the first half of the interval
                 if(target >= nums[leftPointer] && target <= nums[middlePointer]) {
                     // We move the right pointer to the left of the middle pointer
                     rightPointer = middlePointer - 1;
                     // We calculate the new middle pointer
                     middlePointer = (leftPointer + rightPointer) / 2;
                 } else {
                     // We move the left pointer to the right of the middle pointer
                     leftPointer = middlePointer + 1;
                     // We calculate the new middle pointer
                     middlePointer = (leftPointer + rightPointer) / 2;
                 }
            }
          }
        }

        // If the target was not found we return -1
        return -1;
    }

    /*
     * Check is second half of interval is ordered
     */
    private Boolean secondHalfIsOrdered(Integer[] nums ,Integer leftPointer, Integer rightPointer) 
    {
      // We calculate the middle pointer
      Integer middlePointer = (leftPointer + rightPointer) / 2; 
      // We return if the middle pointer is less than the right pointer 
      return nums[middlePointer] < nums[rightPointer];
    }
}