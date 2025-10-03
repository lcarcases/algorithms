import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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

public class NQueensV2 {

    public void checkTestCases() {
		List<Integer> n = Arrays.asList(4, 5, 6, 7, 8);
		for (int i = 0; i<n.size(); i++) {
			System.out.println(i + 1 + ".\tQueens: " + n.get(i) + ", Chessboard: (" + n.get(i) + "x" + n.get(i) + ")");
			int res = solveNQueens(n.get(i));
			System.out.println("\n\tTotal solutions count for " + n.get(i) + " queens on a (" + n.get(i) + "x" + n.get(i) + ") chessboard: " + res);
		}
    }

    	// Function to solve N-Queens problem
	public static int solveNQueens(int n) {
		List<List<Integer>> results = new ArrayList<>();
		List<Integer> solution = new ArrayList<Integer> (Collections.nCopies(n, -1));
		solveNQueensRec(n, solution, 0, results);
		return results.size();
	}

    public static void solveNQueensRec(int n, List<Integer> solution, int row, List<List<Integer>> results) {
		if (row == n) {
			results.add(solution);
			return;
		}

		// Traverse the columns of current row
		for (int i = 0; i < n; i++) {
			// Check if the current row,column is valid
			boolean valid = isValidMove(row, i, solution);
			// If valid, place the queen
			if (valid) {
				// Place the queen
				solution.set(row, i);
				// Recursive call to move to the next row
				// and check for the next queen
				solveNQueensRec(n, solution, row + 1, results);
			} 
		}
	}

	// this method determines if a queen can be placed at proposed_row, proposed_col
	// with current solution i.e. this move is valid only if no queen in current
	// solution may attack the square at proposed_row and proposed_col
	public static boolean isValidMove(int proposedRow, int proposedCol, List<Integer> solution) {
		int oldRow =0, oldCol = 0, diagonalOffset = 0;
		for (int i = 0; i<proposedRow; i++) {
			oldRow = i;
			oldCol = solution.get(i);
			diagonalOffset = proposedRow - oldRow;

			if (oldCol == proposedCol || oldCol == proposedCol - diagonalOffset || oldCol == proposedCol + diagonalOffset) {
				return false;
			}
		}

		return true;
	}
    
}
