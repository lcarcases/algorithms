import java.util.*;

/**
 * Given an array of integers, nums, find all possible subsets of nums, 
 * including the empty set.
 * 
 * Algorithm pattern: Subsets
 */

public class Subsets {

   public void checkTestCases() {
         // Test cases
         Integer[][] inputs = {
                               {},
                               {2, 5, 7},
                               {1, 2},
                               {1, 2, 3, 4},
                               {7, 3, 1, 5}
                             };
         ArrayList<ArrayList<Integer>> subsets = new ArrayList<ArrayList<Integer>>();
         for(int i = 0; i < inputs.length; i++) {
             subsets = createSubsets(inputs[i]);
             System.out.println("For current array: " + Arrays.toString(inputs[i]) + " the subsets are: " + subsets.toString());
         }
   }

   /*
    * Create subsets of the given array of integers
    */
   public ArrayList<ArrayList<Integer>> createSubsets(Integer[] nums) {

       // List of subsets
       ArrayList<ArrayList<Integer>> subsets = new ArrayList<ArrayList<Integer>>();

       // Total number of subsets
       int totalSubsets = (int) Math.pow(2, nums.length);
       // Iterate through all the subsets
       for (int poCurrentSubset = 0; poCurrentSubset < totalSubsets; poCurrentSubset++) {
            // Current subset
            ArrayList<Integer> currentSubset = new ArrayList<Integer>();
            // Iterate through all the numbers in the array to check if the current number should be added to the subset
            for (int posCurrentNum = 0; posCurrentNum < nums.length; posCurrentNum++) {
                // Check if the current number should be added to the subset
                if(currentNumShouldBeAddedToSubset(poCurrentSubset, posCurrentNum) &&
                   !currentNumInSubset(nums[posCurrentNum], currentSubset )) {
                            currentSubset.add(nums[posCurrentNum]);
                }
            }
            // Add the current subset to the list of subsets
            subsets.add(currentSubset);
       }

       // Return the list of subsets
       return subsets;
   }

    /*
     * Check if the current number should be added to the current subset
     */
   public Boolean currentNumShouldBeAddedToSubset(int currentSubset, int posCurrentNum) {

      // Convert 1 to binary (001) and shift it to the left by posCurrentNum
      // Example: posCurrentNum = 2, 1 in binary is 001 if we do 1 << 2 then we move
      // the 1 in 001 two space to the left resulting in 100 that is 4 in decimal,
      // Act as bitmask that isolates the bit at position 2 in currentSubset.
      int temp = 1 << posCurrentNum;

      // Check if position current number should be added to the subset
      // to do that a bitwise AND operation between temp (bitmask) and currentSubset is done
      int shouldContaintsCurrentNum = temp & currentSubset;

      // If the result of the bitwise AND operation is 0 then the current position number should not be added to the subset
      if(shouldContaintsCurrentNum == 0) {
         return false;
      }

      // If the result of the bitwise AND operation is any number different 0
      // then the current number should be added to the subset
      return true;
   }

    /*
     * Check if the current number is in the current subset
     */
   public Boolean currentNumInSubset(int num, ArrayList<Integer> currentSubset ) {
       return currentSubset.contains(num);
   }
}