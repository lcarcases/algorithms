import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

/**
 * Given a chessboard of size n×n, determine how many ways n
 * queens can be placed on the board, such that no 
 * two queens attack each other.

 * A queen can move horizontally, vertically, and diagonally on a 
 * chessboard. One queen can be attacked by another queen if both 
 * share the same row, column, or diagonal.
 * 
 * Algorithm pattern: Backtracking (Recursive)
 */

public class NQueensV3 {

    public void checkTestCases() {
		List<Integer> n = Arrays.asList(4, 5, 6, 7, 8);
		for (int i = 0; i<n.size(); i++) {
			System.out.println(i + 1 + ".\tQueens: " + n.get(i) + ", Chessboard: (" + n.get(i) + "x" + n.get(i) + ")");
			int res = solveNQueens(n.get(i));
			System.out.println("\n\tTotal solutions count for " + n.get(i) + " queens on a (" + n.get(i) + "x" + n.get(i) + ") chessboard: " + res);
		}
    }

    	// Function to solve N-Queens problem
	public int solveNQueens(int n) {
		Stack<Integer> solution = new Stack<>();
        ArrayList<Integer> occupiedCols = new ArrayList<>();
        solution.push(0);
        occupiedCols.add(0);
		int totalWaysSetQueens = solveNQueensStack(n,solution,occupiedCols);
	    return  totalWaysSetQueens;
	}

    public  int solveNQueensStack(int n, Stack<Integer> solution, ArrayList<Integer> occupiedCols) {
       int row = solution.size();
       int col = 0;
       int lastUsedCol = -1;
       int totalWaysSetQueens = 0;
       // While solution is not empty, it means we are still trying to place queens
       // on the chessboard
	   while(!solution.isEmpty()) {
          // We try to place a queen in the current row
          if(col < n ) {
             // If row and col are valid, we can place a queen
             if(isValidMove(row, col, occupiedCols)) {
                // Add the column to the solution
                solution.push(col);
                occupiedCols.add(col);
                // If we have placed all queens, we can count this solution
                // and bactrack to the previous row
                if(solution.size() == n) {
                    // Increase the count of total ways to set queens
                    totalWaysSetQueens++;
                    lastUsedCol = occupiedCols.size() - 1;
                    // We try to place a queen in the next column of the previous row
                    col = occupiedCols.get(lastUsedCol) + 1;
                    solution.pop();
                    // Remove the last column from occupiedCols
                    occupiedCols.remove(occupiedCols.size() - 1);

                // Let's try to place a queen in the next row
                } else {
                    row++;
                    col = 0;
                }
             // We try to place a queen in the next column of the current row
             } else {
                col++;
             }
          // If we have tried all columns in the current row, we need to backtrack
          } else {
            row--;
            lastUsedCol = occupiedCols.size() - 1;
            // We try to place a queen in the next column of the previous row
            col = occupiedCols.get(lastUsedCol) + 1;
            // Remove the last column from occupiedCols
            occupiedCols.remove(lastUsedCol);
            // Remove the last column from the solution
            solution.pop();
            // if we go back to the first row and we still have columns to try
            // we need to add the column to the solution
            if(row == 0 && col < n) {
                // Add the next column of first row to the solution
                solution.push(col);
                occupiedCols.add(col);
                // We continue with the second row
                row = 1;
                col = 0;
            }
          }
       }

       return totalWaysSetQueens;
	}

	// this method determines if a queen can be placed at proposed_row, proposed_col
	// with current solution i.e. this move is valid only if no queen in current
	// solution may attack the square at proposed_row and proposed_col
	public static boolean isValidMove(int row, int col, ArrayList<Integer> occupiedCols) {
        int oldCol = -1;
        int diagonalOffset = -1;
	    for (int oldRow = 0; oldRow < occupiedCols.size(); oldRow++) {
            oldCol = occupiedCols.get(oldRow);
            diagonalOffset = row - oldRow;
            if(col == oldCol || col == (oldCol - diagonalOffset) || col == (oldCol + diagonalOffset)) {
                return false;
            }
        }

        return true;
	}
    
}
