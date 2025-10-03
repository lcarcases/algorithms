import java.util.ArrayList;
import java.util.Stack;

/**
 * Given a chessboard of size n×n, determine how many ways n
 * queens can be placed on the board, such that no 
 * two queens attack each other.

 * A queen can move horizontally, vertically, and diagonally on a 
 * chessboard. One queen can be attacked by another queen if both 
 * share the same row, column, or diagonal.
 * 
 * Algorithm pattern: Backtracking
 */

 /**
  * Notes:
  * Variable stackTrackingCols: 
  *      Tracks the current column position for each row being explored
  *      Used for backtracking to previous positions
  *      Each element represents a column number in the current path
  *      Top element represent the next column to verify in the current row
  * Example for 4x4 board:

    [0,2,0,3] means:
       - Row 0: Queen in column 0
       - Row 1: Queen in column 2 
       - Row 2: Queen in column 0
       - Row 3: Queen in column 3

   * Variable colsWithQueens:
   *     Maintains list of occupied columns
   *     Used to check if a queen can be placed in a column
   * 
   *     Example for 4x4 board:
   * 
   *     [0,2,0,3] means:
             - Columns 0,2,0,3 have queens placed

    * stackTrackingCols: Used for backtracking algorithm control flow
    * colsWithQueens: Used for validating queen placements
*/


public class NQueens {
    

    public void checkTestCases() {
         int totalWaysQueensCanBePlacedInBoardNxN;
         ArrayList<Integer> boards = new ArrayList<Integer>();
         // Boards of size 4x4, 5x5, 6x6, 7x7
         boards.add(4);
         boards.add(5);
         boards.add(6);
         boards.add(7);

         for(int i = 0; i < boards.size(); i++) {
            totalWaysQueensCanBePlacedInBoardNxN = totalWaysQueensCanBePlacedInBoardNxN(boards.get(i));
            System.out.println("For current board size: " + boards.get(i) + " the total ways queens can be placed in board are: " + totalWaysQueensCanBePlacedInBoardNxN);
         }
    }

    /**
     * This method calculates the total ways queens 
     * can be placed in a board of size NxN without
     * attacking each other.
     * @param n
     * @return Total ways queens can be placed in board NxN
     */
    private int totalWaysQueensCanBePlacedInBoardNxN(int n) {

        Stack<Integer> stackTrackingCols = new Stack<>();
        Stack<Integer> colsWithQueens = new Stack<>();
        String[][] board = new String[n][n];
        int removedQueenColumn;
        int col;
        int row;
        int nextPosibleColumn;
        int totalWaysQueensCanBePlacedInBoardNxN = 0;
        Boolean wasPossiblePlaceQueenCurrentPosition;
        Boolean isFirstQueen = true;
        resetBoard(board);
        do {
            // if it is the first queen to be placed in the board
            if(isFirstQueen) {
                row = 0;
                col = 0;
                // we push the first queen column
                stackTrackingCols.push(0);
                isFirstQueen = false;
            // if it is not the first queen to be placed in the board
            } else {
                // We get the next position to verify (row,col)
                row = stackTrackingCols.size()-1;
                col = stackTrackingCols.peek();
            }
            // We check if it is possible to place queen in the next position to verify
            wasPossiblePlaceQueenCurrentPosition = isPossiblePlaceQueenCurrentPosition(board, row, col, colsWithQueens);
            // if it was possible to place the queen
            if(wasPossiblePlaceQueenCurrentPosition) {
                // We place the queen in the board
                board[row][col] = "Q";
                // We save the column where the queen was placed
                colsWithQueens.add(col);
                // if not all queens have been placed in the board
                if(stackTrackingCols.size() < board.length) {
                    // we push the next queen column to check
                    // (next row, column 0)
                    stackTrackingCols.push(0);
                // if all queens have been placed in the board
                // (it is the last queen on the board)
                } else {
                    // We increase the total ways queens can be placed in the board
                    totalWaysQueensCanBePlacedInBoardNxN++;
                    // We remove the last queen placed in the board
                    removedQueenColumn = stackTrackingCols.pop();
                    // We remove the last queen placed in the board
                    board[stackTrackingCols.size()][removedQueenColumn] = "0";
                    // We remove last column used by a queen
                    colsWithQueens.pop();
                    // We reset the board from the row where the last queen was placed
                    resetBoardFromRow(board, stackTrackingCols.size());
                    // if column next to removed one is on the board limit
                    if(removedQueenColumn + 1 < board.length) {
                        // We set it as the next column to verify
                        nextPosibleColumn = removedQueenColumn + 1;
                    // if column next to removed one is out of board limit
                    } else {
                        // We do backtracking to the row before and get column next
                        // to the last column in that row where a queen was placed
                        nextPosibleColumn = stackTrackingCols.pop() + 1;
                        // if there are columns with queens in the board
                        if(colsWithQueens.size() > 0) {
                            // We remove the last column used by a queen
                            colsWithQueens.pop();
                        }
                    }
                    // We push the next column to verify
                    stackTrackingCols.push(nextPosibleColumn);
                }
            // it was not possible to place queen in current position
            } else {
                //  Is possible to place queen in the next column in the current row
                if (isNextColumnCurrentRowValidPosition(stackTrackingCols, board)) {
                    // We set new column to check to the next column in the current row
                    nextPosibleColumn = stackTrackingCols.pop() + 1;
                    // We save the next column to verify
                    stackTrackingCols.push(nextPosibleColumn);
                // It is not possible to place queen in the next column in the current row
                } else {
                    // if there are columns with queens in the board
                    if(colsWithQueens.size() > 0) {
                        // We remove the last column used by a queen
                        colsWithQueens.pop();
                    }
                    removedQueenColumn = stackTrackingCols.pop();
                    // If there are columns with queens in the board
                    if(!stackTrackingCols.isEmpty()) {
                        // We do backtracking to the row before 
                        nextPosibleColumn = stackTrackingCols.pop() + 1;
                        resetBoardFromRow(board, stackTrackingCols.size());
                        // If next posible position is inside the board limit
                        if(nextPosibleColumn < board.length) {
                          // We save the next column to verify
                          stackTrackingCols.push(nextPosibleColumn);
                        // If next posible position is out of the board limit
                        } else {
                            // If there are columns with queens in the board
                            if(stackTrackingCols.size() > 0) {
                              // We do backtracking to the row before
                              nextPosibleColumn = stackTrackingCols.pop() + 1;
                              // We reset the board from the row where the last queen was placed
                              resetBoardFromRow(board, stackTrackingCols.size());
                              // if there are columns with queens in the board
                              if(colsWithQueens.size() > 0) {
                                // We remove the last column used by a queen
                                colsWithQueens.pop();
                              }
                              // If next posible column is inside the board limit
                              if (nextPosibleColumn < board.length) {
                                    // We save the next column to verify
                                    stackTrackingCols.push(nextPosibleColumn);
                              }
                            }
                        }
                    }
                }
            }
          // As long as they have queens placed in the board
        } while(!stackTrackingCols.empty());

        // We return the total ways queens can be placed in the board
        return totalWaysQueensCanBePlacedInBoardNxN;
    }

    /*
     * Check if it is possible to place queen in the current position
     */
    private Boolean isPossiblePlaceQueenCurrentPosition(String[][] board, int row, int col, Stack<Integer> colsWithQueens) {
        // Check Queen is inside board limit
        if(row > board.length - 1 || col > board.length - 1) {
            return false;
        }

        // Check there is not a queen in the same column
        for(int i = 0; i < colsWithQueens.size(); i++) {
            if(col == colsWithQueens.get(i)) {
                return false;
            }
        }

        // Check there is not a queen in the same diagonal
        if(!isDiagonalSafe(board, row, col)) {
            return false;
        }

        return true;
    }

    /*
     * Check if it is possible to place queen in the next column 
     * in the current row
     */
    private Boolean isNextColumnCurrentRowValidPosition(Stack<Integer> stackTrackingCols, String[][] board) {
        int nextColumnCurrentRow = stackTrackingCols.peek() + 1;
        return (nextColumnCurrentRow < board.length);
    }

    /**
     * Reset all the board to 0
     * @param board
     */
    public void resetBoard(String[][] board) {
        for(int row = 0; row < board.length; row++) {
           for(int col = 0; col < board[row].length; col++) {
                 board[row][col] = "0";
           }  
        }
    }

    /**
     * Reset all the board from a specific row to 0
     * @param board
     * @param startRow
     */
    private void resetBoardFromRow(String[][] board, int startRow) {
        for(int row = startRow; row < board.length; row++) {
           for(int col = 0; col < board.length; col++) {
                 board[row][col] = "0";
           }  
        }
    }

    /*
     We only need to check the V up diagonal (left up and right up) in the V down diagonal there is not any queen so far.
   */
   private Boolean isDiagonalSafe(String[][] board, int row, int col) 
   {
      // Check if it is safe to place queen in the left up diagonal and right up diagonal
      return isLeftUpDiagonalSafe(board, row, col) && isRightUpDiagonalSafe(board, row, col);
   }

   /*
    * Check if it is safe to place queen in the left up diagonal
    */
   private Boolean isLeftUpDiagonalSafe(String[][] board, int row, int col) {
       int i = row - 1;
       int j = col - 1;

       while(i >= 0 && j >= 0) {
          if(board[i][j] == "Q") {
             return false;
          } else {
             i--;
             j--;
          }
       }
       return true;
   }

   /*
    * Check if it is safe to place queen in the right up diagonal
    */
   private Boolean isRightUpDiagonalSafe(String[][] board, int row, int col) {
       int i = row - 1;
       int j = col + 1;

        while( i >= 0 && j < board.length) {
           if(board[i][j] == "Q") {
              return false;
           } else {
              i--;
              j++;
           }
        }
        return true;
   }

}
