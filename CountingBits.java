/*
 * For a given positive integer, n, your task is to return an array of length n+1
   such that for each x where 0 ≤ x ≤ n, result[x] is the count of 1s in the binary 
   representation of x.

   We'll use the result table to store the count of 1 bits. Initially, the table will contain all zeros.
   For even:
      result[x] = result[x / 2]
   And for odd:
      result x = result [x / 2] + 1

   Adding base case counts, that is, for the Oth and 1st iterations.

   Example: For n = 10

       Result = [0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2]
 */
import java.util.Arrays;

public class CountingBits {

    public void checkTestCases() {
        int[] testCases = { 1, 2, 3, 4, 5, 10};

        for (int n : testCases) {
            int[] result = countBits(n);
            System.out.println("n = " + n + ": " + Arrays.toString(result));
        }
    }

    private int[] countBits(int n) {
        int[] result = new int[n+1];
        result[0] = 0;
        result[1] = 1;
        for(int i=0; i<=n; i++) {
           if(i % 2 == 0) {
               result[i] = result[i / 2];
           } else {
               result[i] = result[i / 2] + 1;
           }
        }

        return result;
    }
}