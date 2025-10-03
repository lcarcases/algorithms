import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class CoinChange {

    /**
     * Imagine you have a piggy bank, and you want to use the coins inside to make a 
     * certain amount, like 11 dollars. But you only have coins like $1, $2, and $5. 
     * You need to find the smallest number of coins to make exactly 11 dollars.

       Here’s how we figure it out:

       1-) Break It Down:
             First, we try using one coin. For example, if we take a $5 coin, 
             now we need to make $6 (because 11 - 5 = 6).
             If we take a $2 coin, we’ll need to make $9 (11 - 2 = 9).
             If we take a $1 coin, we’ll need to make $10 (11 - 1 = 10).

       2-) Ask the Same Question:
             For each new amount (6, 9, 10), we ask the same question: "What’s the smallest number of coins to make this amount?"

       3-) Remember the Answers:
             If we’ve already figured out how to make $6, $9, or $10, 
             we don’t need to calculate it again—we just look it up! 
             This is like writing the answers in a notebook so we don’t forget.

       4-) Stop When It’s Easy:
             If we need to make $0, we’re done! That’s easy—we don’t need any coins.

       5-) Add It Up:
             Once we’ve solved all the smaller problems, we combine the answers to find out 
             how many coins we need to make $11.


       The subproblems here are the amounts of coins we need to make with the remaining coins. 
       We can use a recursive approach to solve this problem.
     * 
     * 
     * Note: The +1 in smallestAmountCoinsToReachTarget = Math.min(smallestAmountCoinsToReachTarget, numbersOfCoinTakenSoFar + 1);
     * is because leaf node "target = 0" return 0 coins needed, so parent node receive from leaf node 0 coin, but in fact for parent node
     * we need one coin, because of that we add 1 to result of leaf node (0 coins leaf node  + 1 coin = 1) and so on.
     * 
    */
    
    public void checkTestCases() {
        int[][] coins = {
                         {2, 3, 4, 5}, 
                         {1, 4, 6, 9}, 
                         {6, 7, 8}, 
                         {1, 2, 3, 4, 5}, 
                         {14, 15, 18, 20}
                        };
        int[] targets = {7, 11, 27, 41, 52};

        for(int i = 0; i < targets.length; i++) {
            // Create a HashMap to store memoized results for the minimum number of coins needed to reach each target
            Map<Integer, Integer> memo = new HashMap<>();
            // Calculate the minimum number of coins needed to reach the current target using the given coins and memoization
            int minimumAmountCoins = minimunAmountCoinsToReachTarget(coins[i], targets[i], memo);
            System.out.println("Minimum amount of coins needed to reach target " + targets[i] + "with coins " + Arrays.toString(coins[i]) + " is: " + minimumAmountCoins);
        }
    }

    
    /**
     * This method calculates the minimum number of coins required to reach a given target amount.
     * It uses a recursive approach to find the solution.
     *
     * @param coins  An array of integers representing the denominations of the coins available.
     * @param target The target amount to be reached using the minimum number of coins.
     * @param memo   An array to store the minimum number of coins required for each target amount.
     * @return The minimum number of coins required to reach the target amount. 
     *         Returns 0 if the target is 0, and -1 if the target cannot be reached with the given coins.
     */
    public int minimunAmountCoinsToReachTarget(int[] coins, int target, Map<Integer,Integer> memo) {

        // Initialize the smallest amount of coins to reach the target with a large value (used for comparison)
        int smallestAmountCoinsToReachTarget = Integer.MAX_VALUE;

        // If the target is 0, then no coins are needed
        if(target == 0) {
            return 0;
        }

        // If the target is negative, then it is not possible to reach the target with the given coins
        if(target < 0) {
            return -1;
        }
        int numbersOfCoinTakenSoFar;
        // For each target amount, try all coins to find the smallest amount of coins needed
        for (int coin : coins ) {
            // Calculate the remaining target amount after taking the current coin
            int remainingTarget = target - coin;
            // Check if the remaining target has already been calculated
            if(memo.containsKey(remainingTarget)) {
                // If it has, get the number of coins needed to reach the remaining target
                numbersOfCoinTakenSoFar = memo.get(remainingTarget);
            } else {
                // If it hasn't, calculate the number of coins needed to reach the remaining target
                numbersOfCoinTakenSoFar = minimunAmountCoinsToReachTarget(coins, remainingTarget, memo);
            }

            // If the remaining target is negative, then it is not possible to reach the target with the given coins
            if(numbersOfCoinTakenSoFar != -1) {
                // Update the smallest amount of coins needed to reach the target
                smallestAmountCoinsToReachTarget = Math.min(smallestAmountCoinsToReachTarget, numbersOfCoinTakenSoFar + 1);
            }
        }

        // If  after try all coins for the current target, 
        // the smallest amount of coins needed is still the maximum value, 
        // then it was not possible to reach the target and 
        // we indicate this by setting memo for that target to -1.
        if(smallestAmountCoinsToReachTarget == Integer.MAX_VALUE) {
            memo.put(target,-1);
        }
        // Otherwise, we store the smallest amount of coins needed to reach the target in the memo array.
        else {
            memo.put(target,smallestAmountCoinsToReachTarget);
        }

        // Return the smallest amount of coins needed to reach the target
        return memo.get(target);       


    }
}
