import java.util.Arrays;

/*
 * Given an array, nums, containing n distinct numbers in the 
 * range [0,n], return the only number in the range that is 
 * missing from the array.
 * 
 * For this problem we iterate the array swapping positions
 * 
 * Algorithm pattern: Cyclic Sort
 * 
 * For example: Find missing number in array [4, 0, 3, 1] 
 * 
 *               [4, 0, 3, 1]
 *  Iteration 1: [0, 4, 3, 1]
 *  Iteration 2: [0, 4, 1, 3]
 *  Iteration 3: [0, 1, 4, 3]
 */

public class MissingNumber {
    public void checkTestCases() {
       int[][] inputNumbers = {
                                {4, 0, 3, 1},
                                {8, 3, 5, 2, 4, 6, 0, 1},
                                {1, 2, 3, 4, 6, 7, 8, 9, 10, 5},
                                {0},
                                {1, 2, 3, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 23}
                              };
        for (int[] numbers : inputNumbers) {
            int missingNumber = findMissingNumber(numbers);
            if(missingNumber == -1) {
                System.out.println("There is no missing number in the array " + Arrays.toString(numbers));
                continue;
            }
            System.out.println("The missing number in the array " + Arrays.toString(numbers) + " is: " + missingNumber);
        }
    }

    /*
     * This method finds the missing number in an array of integers from 0 to n.
     */
    private int findMissingNumber(int[] nums) {
        // Left position we are going to swap
        int leftPos = 0;
        // While not reached the end of the array
        while (leftPos < nums.length) {
            // While the current left number is not in the correct position 
            // and is within the array bounds
            while ( nums[leftPos] != leftPos && 
                    nums[leftPos] < nums.length
                 ) { 
                // We save the correct position of nums[leftPos] number 
                int rightPos   = nums[leftPos];
                // We temporarily save the left number we are going to swap
                int leftValue  = nums[leftPos];
                // We temporarily save the right number we are going to swap
                int rightValue = nums[rightPos];
                // We swap the numbers
                nums[leftPos]    = rightValue;
                nums[rightPos]   = leftValue;
            }
            // Once we get left number be in the correct position
            // or current left number is out of bounds
            // we move to the next number
            leftPos += 1;
        }

        return identifyMissingNumber(nums);
               
    }

    /*
     * This method identifies the missing number in the array.
     */
    private int identifyMissingNumber(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            // The missing number is the one that is not in the correct position
            if (nums[i] != i) {
                return i;
            }
        }

        return -1;
    }
}
