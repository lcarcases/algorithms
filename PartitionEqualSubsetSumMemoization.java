import java.util.Arrays;

public class PartitionEqualSubsetSumMemoization {
    

    public void checkTestCases() {

        int[][] testCases = {
                             {3, 1, 1, 2, 2, 1},
                             {1, 3, 7, 3}, 
                             {1, 2, 3},
                             {1, 2, 5}, 
                             {1, 3, 4, 8},
                             {1, 2, 3, 2, 3, 5},
                             {1, 5, 3, 2, 3, 19, 3},
                             {1, 2, 3, 5, 3, 2, 1}
                         };

        for (int i = 0; i < testCases.length; i++) {
            int[] nums = testCases[i];
            Boolean result = false;
            int sum = 0;
            for (int index = 0; index < nums.length; index++) {
                 sum += nums[index];
            }

            // If is even, we can partition
            if (sum % 2 == 0) {
                int [][] memo = new int[nums.length][sum / 2 + 1];
                for (int j = 0; j < nums.length; j++) {
                    Arrays.fill(memo[j], -1); // Initialize memoization table with -1
                }
                int target = sum / 2;
                result = canFindSum(0,target, memo, nums);
            }
            else {
                // If is odd, we cannot partition two subsets with equal sum
                result = false;
            }
            // Print the result for each test case
            String  resultString = result ? "can be partitioned into equal subset sum" : "cannot partitioned  into equal subset sum";

            System.out.println("Array: " + Arrays.toString(testCases[i])  + ": " + resultString);
        }
             
    }

    /*
     * This method checks if we can find a subset of nums that sums up to target.
     * It uses memoization to store results of subproblems to avoid redundant calculations.
     *  @param i     The current index in the nums array.
     *  @param target The remaining target sum we want to achieve.
     *  @param memo  A 2D array used for memoization to store results
     *               of subproblems to avoid redundant calculations.
     *  @param nums  The array of numbers we are trying to partition.
     *  @return      Returns true if a subset with the required sum is found, false otherwise.
     *  
     *  memo[i][target] = 1 means we can find a subset with the required sum
     *  memo[i][target] = 0 means we cannot find a subset with the required sum
     *  memo[i][target] = -1 means we have not yet computed the result for this subproblem
     */
    private Boolean canFindSum(int i, int target, int[][] memo, int[] nums) {
        if(target == 0) {
            // Found a subset with the required sum
            return true; 
        }

        if(i >= nums.length || target < 0) {
            // No more elements to consider or target is negative
            return false; 
        }

        if(memo[i][target] != -1) {
            // Return true if memoized value is 1, false if it is 0
            return memo[i][target] == 1; 
        }

        // Check if we can find the sum by including (target - nums[i]) current item
        if(canFindSum(i+1, target - nums[i], memo, nums)) {
            memo[i][target] = 1;
            return true;
        }

        // Check if we can find the sum by excluding (target) current item
        if(canFindSum(i+1, target, memo, nums)) {
            memo[i][target] = 1;
            return true;
        } else {
            memo[i][target] = 0;
        }

        return false;


    }
}
