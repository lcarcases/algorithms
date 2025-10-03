import java.util.*;

/**
 * The Jump Game problem tests your ability to determine 
 * if you can reach the last index of an array.
 * 
 * You are given an array nums where nums[i] represents the maximum 
 * number of steps you can jump forward from index i.
 * Your task is to determine whether you can reach the last index 
 * starting from index 0.
 * 
 * Examples: 
 * 
 * For current array:[2, 3, 1, 1, 9] the player can reach the end
 * For current array:[3, 2, 1, 0, 4] the player can't reach the end
 * 
 * Pattern Category: Greedy Algorithm
 */

public class JumpGame {

  public void checkTestCases() {
     // We initialize test cases
     int[][] nums = {
                     {3, 2, 2, 0, 1, 4},
                     {2, 3, 1, 1, 9},
                     {3, 2, 1, 0, 4},
                     {0},
                     {1},
                     {4, 3, 2, 1, 0},
                     {1, 1, 1, 1, 1},
                     {4, 0, 0, 0, 1},
                     {3, 3, 3, 3, 3},
                     {1, 2, 3, 4, 5, 6, 7}
                    };
     Boolean canIReachEnd;
     for (int i = 0; i < nums.length; i++) {
        // For each test case we call the jumpGame method
        canIReachEnd = jumpGame(nums[i]);
        if(canIReachEnd) {
           System.out.println("For current array:" + Arrays.toString(nums[i]) + " the player can reach the end");
        } else {
           System.out.println("For current array:" + Arrays.toString(nums[i]) + " the player can't reach the end");
        }
        
     }
  }


  private Boolean jumpGame(int[] nums) {
      // We are going to start from the end of the array
      int targetPosition = nums.length - 1;
      // We check if we can reach the target position from the penultimate position
      int currentPosition = targetPosition -1;
      Boolean existPathToEnd = true;
      Boolean canIReachTargetPosition;
      // While i dont reach the beginning of the array
      while(currentPosition >= 0) {
         // We check if we can reach the target position from the current position
         canIReachTargetPosition = canIReachTargetPosition(nums,targetPosition,currentPosition);
         // If we can reach the target position,  my new target position will be the current position
         if(canIReachTargetPosition) {
            targetPosition = currentPosition;
         }
         // We decrease current position, to check if we can reach the target position from there
         currentPosition = currentPosition - 1;
      }

      // If the target position is 0, it means we can reach the end
      if (targetPosition == 0) {
         return true;
      }

      // If the target position is different from 0, it means we can't reach the end
      return false;
  }

  /**
   * This method checks if we can reach the target position from the current position
   * @param nums
   * @param targetPosition
   * @param currentPosition
   * @return
   */ 
  private Boolean canIReachTargetPosition(int[] nums, int targetPosition, int currentPosition) {
       // Get the number of steps allowed from the current position
       int allowedSteps = nums[currentPosition];
       // Get the space between the current position and the target position
       int spaceBetweenCurrentAndTargetPosition = targetPosition - currentPosition;
       // If the allowed steps are greater or equal to the space between the current position and the target position
       if(allowedSteps >= spaceBetweenCurrentAndTargetPosition) {
          // We can reach the target position
          return true;
       }
         // We can't reach the target position                                            
       return false;
  }
}