import java.util.Arrays;

/*
 * Given an array of integers, find all unique triplets in the array 
 * that give the sum of an specific target. value.
 * 
 * Algorithm: Variation of Two Pointers
 * 
 * Iteration process with 3 pointers:
 * 
 * 
 * Pivot  low            high
 *   |     |              |
 *   3,    7, 1, 2, 8, 4, 5
 * 
 *           ...
 *  
 *  Pivot    low         high
 *   |        |           |
 *   3,    7, 1, 2, 8, 4, 5
 * 
 *           ...
 * 
 *       Pivot    low     high
 *         |       |        |
 *   3,    7,      1, 2, 8, 4, 5
 */

public class SumThreeValues {
   public void checkTestCases() {
           Integer[][] testCases = {
              {3, 7, 1, 2, 8, 4, 5},
              {-1, 2, 1, -4, 5, -3},
              {2, 3, 4, 1, 7, 9},
              {1, -1, 0},
              {2, 4, 2, 7, 6, 3, 1},
           };

           Integer[] targets = {10, 7, 20, -1, 8};
           String conclusion;

           for(Integer i = 0; i < testCases.length; i++) {
             conclusion = "For array: " + Arrays.toString(testCases[i]);
             conclusion += existThreeValuesSumTarget(testCases[i], targets[i]) ? " exist three numbers that sum: " : " not exist three numbers that sum " ;
             conclusion += targets[i].toString();
             System.out.println(conclusion); 
           }
   }

/*
  In this algotithm we use 3 pointers to find the sum of 3 values that sums the target.
     The first pointer is "i" that is fixed, for example, at first time in position 0, then 1, etc until nums array length - 2.
     The second pointer is low which initial value is "i + 1" and in each iteration is incremented in one to reach the high pointer"
     The third pointer is high which initial value is "nums.length - 1" and in each iteration is decremented in one to reach the low pointer"
*/
public boolean existThreeValuesSumTarget(Integer[] nums, Integer target) {
      // Sort the array
      Arrays.sort(nums);
      int low;
      int high;
      int i = 0;
      Integer sumThreeValues;
      boolean existThreeNumberSumTarget = false;
      // Slow cicle that iterate the Pivot pointer
      while (i < nums.length - 2 && !existThreeNumberSumTarget ) {
         low = i + 1;
         high = nums.length - 1;
         // Fast cicle that iterate the low and high pointers for each fixed Pivot pointer
         while (differenceHighLowGreatherThanOne(low,high) && !existThreeNumberSumTarget) {
            sumThreeValues = sumThreeValues(i, low, high, nums);
            // If the sum of the three values is equal to the target, then we found the three values
            if (sumThreeValues == target) {
               existThreeNumberSumTarget = true;
            // If the sum of the three values is less than the target, then we need to increase the low pointer
            } else if(sumThreeValues < target ) {
               low++;
            // If the sum of the three values is greater than the target, then we need to decrease the high pointer
            } else {
               high--;
            }
         }
         i++;
      }  
      // Return if the three values exist
      return existThreeNumberSumTarget;
   }

   /*
    * This method is used to sum the three values of the array 
    * in the given indexes
    */
   private Integer sumThreeValues(Integer i, Integer low, Integer high, Integer[] nums) {
         return nums[i] + nums[low] + nums[high];
   }

   /*
    * This method is used to determine if the difference between
    * the high and low pointers is greater than one
    */
   private Boolean differenceHighLowGreatherThanOne(Integer low, Integer high) {
         return high - low >= 1;
   }


}