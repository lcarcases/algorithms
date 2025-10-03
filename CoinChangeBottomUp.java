/*
 * Example
 *
Let coins = [1, 2, 5] and amount = 11.

Initialization:
dp array of size 12:
dp = [0, inf, inf, inf, inf, inf, inf, inf, inf, inf, inf, inf]

memo[5] = 2 means that 2 coins are needed to reach the amount of 5.

Fromula: min(dp[a], 1 + dp[a - coin])

a: Current amount we are trying to reach
dp[a]: Minimum number of coins needed to reach amount "a"
1 + dp[a - coin]: If we use the current coin, we add 1 to the minimum number of coins needed to reach the remaining amount (c - coin).

Iteration:

a = 1:

    Coin 1: dp[1] = min(inf, 1 + dp[1-1]) = min(inf, 1 + dp[0]) = min(inf, 1 + 0) = 1
    
    dp = [0, 1, inf, inf, inf, inf, inf, inf, inf, inf, inf, inf]

a = 2:

    Coin 1: dp[2] = min(inf, 1 + dp[2-1]) = min(inf, 1 + dp[1]) = min(inf, 1 + 1) = 2

    Coin 2: dp[2] = min(2, 1 + dp[2-2]) = min(2, 1 + dp[0]) = min(2, 1 + 0) = 1
    
    dp = [0, 1, 1, inf, inf, inf, inf, inf, inf, inf, inf, inf]

a = 3:

    Coin 1: dp[3] = min(inf, 1 + dp[3-1]) = min(inf, 1 + dp[2]) = min(inf, 1 + 1) = 2

    Coin 2: dp[3] = min(2, 1 + dp[3-2]) = min(2, 1 + dp[1]) = min(2, 1 + 1) = 2

    dp = [0, 1, 1, 2, inf, inf, inf, inf, inf, inf, inf, inf]

a = 4:

    Coin 1: dp[4] = min(inf, 1 + dp[4-1]) = min(inf, 1 + dp[3]) = min(inf,1 + 2) = 3
    
    Coin 2: dp[4] = min( 3 , 1 + dp[4-2]) = min( 3 , 1 + dp[2]) = min( 3 , 2)    = 2
    
    dp = [0, 1, 1, 2, 2, inf, inf, inf, inf, inf, inf, inf]
    
a = 5:

    Coin 1: dp[5] = min(inf, 1 + dp[5-1]) = min(inf, 1 + dp[4]) = min(inf,1 + 2) = 3
    
    Coin 2: dp[5] = min( 3 , 1 + dp[5-2]) = min( 3 , 1 + dp[3]) = min( 3 ,1 + 2) = 3
    
    Coin 5: dp[5] = min( 3 , 1 + dp[5-5]) = min( 3 , 1 + dp[0]) = min( 3 ,1 + 0) = 1
    
    dp = [0, 1, 1, 2, 2, 1, inf, inf, inf, inf, inf, inf] 
    
a = 6: 

   Coin 1: dp[6] = min(inf , 1 + dp[6-1]) = min(inf, 1 + dp[5]) = min(inf, 1 + 1) = 2
    
   Coin 2: dp[6] = min( 2 , 1 +  dp[6-2]) = min( 2 , 1 + dp[4]) = min( 3 , 2) = 2

   Coin 5: dp[6] = min( 2 , 1 +  dp[6-5]) = min( 2 , 1 + dp[1]) = min( 2 , 1 + 1) = 2

   dp = [0, 1, 1, 2, 2, 1, 2, inf, inf, inf, inf, inf]

   ... and so on until c = 11

 */

import java.util.Arrays;

public class CoinChangeBottomUp {
    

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
            // Calculate the minimum number of coins needed to reach the current target using the given coins
            Double minimumAmountCoins = minimumAmountCoinsToReachTarget(coins[i], targets[i]);
            System.out.println("Minimum amount of coins needed to reach target " + targets[i] + " with coins " + Arrays.toString(coins[i]) + " is: " + minimumAmountCoins);
        }
    }

    private Double minimumAmountCoinsToReachTarget(int[] coins, int target) {
        Double[] memo = new Double[target + 1];
        Arrays.fill(memo, Double.POSITIVE_INFINITY);
        int currentCoin;
        memo[0] = 0.0; // Base case: 0 coins are needed to reach the target of 0
        for(int currentTarget = 1; currentTarget <= target; currentTarget++) {
            for(int coinPos = 0; coinPos < coins.length; coinPos++) {
                currentCoin = coins[coinPos];
                 if(currentCoin <= currentTarget) {
                    memo[currentTarget] = Math.min(memo[currentTarget], 1 + memo[currentTarget - currentCoin]);
                 }
            }
        }

        if (Double.isInfinite(memo[target])) {
            memo[target] = -1.0; // If no coins can make up the current target, set it to -1
        }

        return memo[target];
    }
}
