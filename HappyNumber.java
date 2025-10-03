/*
 * A happy number is a number that, when you replace it with the sum of 
 * the squares of its digits, eventually reaches 1. If it enters a cycle that 
 * never reaches 1, it's an unhappy (or sad) number.
 * 
 * Example 19:
 *   1^2 + 9^2 = 82
 *   8^2 + 2^2 = 68
 *   6^2 + 8^2 = 100
 *   1^2 + 0^2 + 0^2 = 1 (Happy Number)
 * 
 * Example 4:
 *   4^2 = 16
 *   1^2 + 6^2 = 37
 *   3^2 + 7^2 = 58
 *   5^2 + 8^2 = 89
 *   8^2 + 9^2 = 145
 *   1^2 + 4^2 + 5^2 = 42
 *   4^2 + 2^2 = 20
 *   2^2 + 0^2 = 4 (Unhappy Number)   
 * 
 *   Solution strategy: Cycle Detection Algorithm using two pointers (slow & fast)
 */

public class HappyNumber {

    public void checkTestCases() {
       Integer[] testCases = {1, 5, 19, 25, 7};
       for (Integer testCase : testCases) {
          String isHappyNumber = this.isHappyNumber(testCase) ? " It is a Happy Number" : " Is not a Happy Number";
          System.out.println(testCase + isHappyNumber);
          
       }
    }
  
    private boolean isHappyNumber(Integer number) {
       Integer slow = -1;
       Integer fast = -2;
       Boolean isHappyNumber = false;
       Boolean firstTime = true;
       Integer sum;
       // We iterate until we find a cycle or the number is happy
       while (!isHappyNumber && slow != fast ) {
          // If first time we init slow and fast pointers
          if(firstTime) {
             slow = number;
             fast = number;
             firstTime = false;
          }
          sum = sumOfSquares(slow);
          // If the sum is 1, the number is happy
          if (sum == 1) {
             isHappyNumber = true;
          }
          // We update the slow pointer to the sum of the squares of the digits last number
          slow = sum;
          // We iterate twice the fast pointer
          for (int i = 0; i < 2; i++) {
             sum = sumOfSquares(fast);
             // If the sum is 1, the number is happy
             if (fast == 1) {
                return true;
             }
             // We update the fast pointer to the sum of the squares of the digits last number
             fast = sum;
          }
       }
  
       return isHappyNumber;
    }
  
    private Integer sumOfSquares(Integer number) {
        // Takes int part of result of division. 
        // Remove the last digit ( Ejemp: 25/10 = 2) 
        Integer result = number/10;
        // Takes the rest of the division ( Ejemp: 25%10 = 5)
        Integer lastDigit = number % 10;
        Integer sum = 0;
        // In each iteration remove the last digit 
        // and add the square of the last digit 
        // (Ejemp: 125 First iteration remove 5 (remain 12) and add 5^2, 
        // second iteration remove 2 (left 1) and add 2^2
        // third iteration remove 1 (left 0) and add 1^2)
        while (result > 0) {
            sum += (int)Math.pow(lastDigit,2);
            // Remove the last digit in each iteration
            result = result/10;
            lastDigit = result % 10;
        } 
        // Add the square of the last digit once get out of the loop
        sum += (int)Math.pow(lastDigit,2);
  
        return sum;
    }
    
  }