import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


/**
 * The Knapsack Problem is a famous combinatorial optimization problem 
 * where you have a limited capacity backpack (knapsack) and a set of
 * items, each with a weight and value. The goal is to determine 
 * the maximum value you can carry in the knapsack without 
 * exceeding its capacity.
 * 
 * Example:
 * 
 * Weights(W): { 1, 2, 3, 5 }
 * Profits(P): { 1, 5, 4, 8 }
 * 
 * Capacity(c): 6
 * 
 * DP:
 * 
 * Each cell in the DP table represents 
 * the maximum profit that can be achieved
 * 
 * Items/Capacity | 0 | 1 | 2 | 3 | 4 | 5 | 6   (Weights or Capacity)
 * ---------------|---|---|---|---|---|---|---
 * item 0         | 0 | 0 | 0 | 0 | 0 | 0 | 0
 * item 1         | 0 | 1 | 1 | 1 | 1 | 1 | 1
 * item 2         | 0 | 1 | 5 | 6 | 6 | 6 | 6
 * item 3         | 0 | 1 | 5 | 6 | 6 | 9 |10
 * item 4         | 0 | 1 | 5 | 6 | 6 | 9 |10
 */

/**
 * 
 * Formula: dp[i][c] = max(P[i-1] + dp[i-1][c-W[i-1]], dp[i-1][c])
 * 
 * Dynamic Programming Formula for Knapsack Problem:

Formula:
dp[i][c] = max(P[i-1] + dp[i-1][c - W[i-1]], dp[i-1][c])

Explanation:
1. The formula calculates the maximum profit for item 'i' and capacity 'c'.

2. Key Components:
   - P[i-1]: Profit of the current item.
   - W[i-1]: Weight of the current item.
   - dp[i-1][c - W[i-1]]: Maximum profit with the remaining capacity after including the current item.
   - dp[i-1][c]: Maximum profit without including the current item.

3. Decision Breakdown:
   - **Include Current Item**: P[i-1] + dp[i-1][c - W[i-1]]
     - Add the profit of the current item (P[i-1]) to the best obtainable profit for the remaining capacity (dp[i-1][c - W[i-1]]).
   - **Exclude Current Item**: dp[i-1][c]
     - Take the best profit achievable for the current capacity without including the current item (dp[i-1][c]).

4. Interpretation:
   - The formula selects the maximum value between including and excluding the current item to ensure optimal profit.
   - If including the item results in higher profit without exceeding the capacity, it is selected.
   - Otherwise, the best profit without the item is retained.
*
*
*/

/**
 * The Knapsack class provides methods to solve the 0/1 knapsack problem.
 * It includes a method to check multiple test cases and a method to maximize
 * the total profit of items that can be included in a knapsack with a given capacity.
 */
public class Knapsack {

    /**
     * This method checks multiple test cases for the knapsack problem.
     * It initializes arrays of weights, profits, and capacities, and then
     * calls the maximizeTotalProfitItemsInKnapsack method for each test case.
     * The results are printed to the console.
     */
    public void checkTestCases() {

        int[][] allWeights = {
                            { 1, 2, 3, 5 },
                            { 4 },
                            { 2 },
                            { 3, 6, 10, 7, 2 },
                            { 3, 6, 10, 7, 2, 12, 15, 10, 13, 20 }
                          };

        int[][] allProfits = {
                            { 1, 5, 4, 8 },
                            { 2 },
                            { 3 },
                            { 12, 10, 15, 17, 13 },
                            { 12, 10, 15, 17, 13, 12, 30, 15, 18, 20 }
                          };

        int[] capacities = { 6, 3, 3, 10, 20 };

        for(int i=0; i < allWeights.length; i++) {
            int[] weights = allWeights[i];
            int[] profits = allProfits[i];
            int capacity = capacities[i];
            int totalItems = weights.length;
            ArrayList<Integer> selectedItems = maximizeTotalProfitItemsInKnapsack(profits, weights, capacity, totalItems);
            System.out.println("For weights " + Arrays.toString(weights) + " and profits: " + Arrays.toString(profits) + " and capacity: " + capacity + " items to be added to knapsack are: " + selectedItems);
        }

    }

    /**
     * This method calculates the maximum total profit of items that can be included
     * in a knapsack with a given capacity using dynamic programming.
     * It returns a list of selected items that maximize the total profit.
     *
     * @param profits    An array of profits for each item.
     * @param weights    An array of weights for each item.
     * @param capacity   The maximum capacity of the knapsack.
     * @param totalItems The total number of items.
     * @return           A list of selected item indices that maximize the total profit.
     */
    public ArrayList<Integer> maximizeTotalProfitItemsInKnapsack(int[] profits, int[] weights, int capacity, int totalItems) {

        // Initialize the profits matrix with dimensions (totalItems+1) x (capacity+1)
        int[][] profitsMatrix = new int[totalItems+1][capacity+1];

        // Initialize the list to store selected items
        ArrayList<Integer> selectedItems = new ArrayList<Integer>();

        // Initialize the remaining capacity of the knapsack
        int remainingCapacity = capacity;

        // Initialize the profits matrix with base cases
        initProfitsMatrix(profitsMatrix, capacity, totalItems);

        // Fill the profits matrix using dynamic programming
        for (int currentItem = 1; currentItem < profitsMatrix.length; currentItem++) {
            for (int currentCapacity = 1; currentCapacity < profitsMatrix[0].length; currentCapacity++) {
                // Get the profit and weight of the current item
                int profitCurrentItem = profits[currentItem-1];
                int weightCurrentItem = weights[currentItem-1];
                
                // Calculate the remaining capacity after adding the current item
                int weightsRemainingAfterAddingCurrentItem = currentCapacity - weightCurrentItem;

                // Get the best profit so far without including the current item
                int bestProfitSoFarWithoutCurrentItem = profitsMatrix[currentItem-1][currentCapacity];

                // If the current item cannot be added due to weight constraints
                if (weightsRemainingAfterAddingCurrentItem < 0) {
                    // Carry forward the best profit so far without including the current item
                    profitsMatrix[currentItem][currentCapacity] = bestProfitSoFarWithoutCurrentItem;
                    continue;
                }

                // Get the best profit with the remaining capacity after adding the current item
                int bestProfitWithRemainingCapacityAfterAddingCurrentItem = profitsMatrix[currentItem-1][weightsRemainingAfterAddingCurrentItem];

                // Calculate the profit including the current item
                int profitIncludingCurrentItem = profitCurrentItem + bestProfitWithRemainingCapacityAfterAddingCurrentItem;

                // Update the profits matrix with the maximum profit achievable
                profitsMatrix[currentItem][currentCapacity] = Math.max(profitIncludingCurrentItem, bestProfitSoFarWithoutCurrentItem);
            }
        }

        // Trace back the selected items from the profits matrix
        for (int item = profitsMatrix.length-1; item > 0; item--) {
            int lastCapacity = profitsMatrix[item].length-1;

            // Check if the current item was included in the optimal solution
            if (profitsMatrix[item][lastCapacity] != profitsMatrix[item-1][lastCapacity] && 
                remainingCapacity >= weights[item-1]) {
                // Add the item to the list of selected items
                selectedItems.add(item);

                // Update the remaining capacity of the knapsack
                remainingCapacity -= weights[item-1];
            }
        }

        // Sort the selected items in ascending order
        Collections.sort(selectedItems);

        // Return the list of selected items
        return selectedItems;

    }

    /**
     * This method initializes the profits matrix used in the dynamic programming
     * solution for the knapsack problem. It sets the profits to 0 for cases where
     * there are no items or the capacity is 0.
     *
     * @param profitsMatrix The matrix to store the maximum profits for subproblems.
     * @param capacity      The maximum capacity of the knapsack.
     * @param totalItems    The total number of items.
     */
    private void initProfitsMatrix(int[][] profitsMatrix, int capacity, int totalItems) {
       // If there are no items, then the profits for any capacity is 0
       for( int c=0; c < capacity; c++) {
            profitsMatrix[0][c] = 0;
       }

       // If the capacity is 0, then no item can be added and the profits are 0
       for( int i=0; i < totalItems; i++) {
            profitsMatrix[i][0] = 0;
       }
    }
}
