import java.util.Arrays;

import javax.xml.crypto.dsig.Manifest;

public class KnapsackMemoization {
    
    public void checkTestCases() {

        int[][] weights = {
            { 1, 2, 3, 5 },
            { 4 },
            { 2 },
            { 3, 6, 10, 7, 2 },
            { 3, 6, 10, 7, 2, 12, 15, 10, 13, 20 }
        };

        int[][] values = {
            { 1, 5, 4, 8 },
            { 2 },
            { 3 },
            { 12, 10, 15, 17, 13 },
            { 12, 10, 15, 17, 13, 12, 30, 15, 18, 20 }
        };

        int[] capacity = { 6, 3, 3, 10, 20 };

        for(int i = 0; i < weights.length; i++) {
            int totalItems = weights[i].length;
            int maxCapacity = capacity[i];
            int item = weights[i].length; //- 1;
            int remainCapacity = capacity[i];
            Integer[][] memo = new Integer[totalItems][maxCapacity];
            // Initialize memo array with -1
            for(int row = 0; row < memo.length; row++) {
                for(int col = 0; col < memo[row].length; col++) {
                    memo[row][col] = -1;
                }  
             }
            int maxProfit = calculateMaxProfit(item,remainCapacity,weights[i], values[i],memo);
            System.out.println("For weights " + Arrays.toString(weights[i]) + " and profits: " + Arrays.toString(values[i]) + " and capacity: " + capacity[i] + " max profit is: " + String.valueOf(maxProfit));
        }
    }

    private int calculateMaxProfit(int item, int remainCapacity,int[] weights, int[] values, Integer[][] memo) {
        
        // Base case: no items or capacity left
        if(item == 0 || remainCapacity == 0) {
         return 0;
        }

        // if already calculated, return the value from memoization table
        if(memo[item-1][remainCapacity-1] != -1) {
            return memo[item-1][remainCapacity-1];
        }
        
        if(weights[item-1] <= remainCapacity) {
             // Profit including the current item
             int profitIncludingCurrentItem = values[item-1] + calculateMaxProfit(item-1, remainCapacity - weights[item-1], weights, values, memo);
             // Profit excluding the current item
             int profitExcludingCurrentItem = calculateMaxProfit(item-1, remainCapacity, weights, values, memo);

             memo[item-1][remainCapacity-1] = Math.max(profitIncludingCurrentItem, profitExcludingCurrentItem);

             return memo[item-1][remainCapacity-1];
         // If the current item cannot be included, skip it
        } else {
            memo[item-1][remainCapacity-1] = calculateMaxProfit(item-1, remainCapacity, weights, values, memo);
        }

        return memo[item-1][remainCapacity-1];

    }
}