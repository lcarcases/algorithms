import java.util.*;

public class WordSearch {
    public void checkTestCases() {
        Character[][][] boards = {
                    {{'E', 'D', 'X', 'I', 'W'},
                    {'P', 'U', 'F', 'M', 'Q'},
                    {'I', 'C', 'Q', 'R', 'F'},
                    {'M', 'A', 'L', 'C', 'A'},
                    {'J', 'T', 'I', 'V', 'E'}},

                    {{'E', 'D', 'X', 'I', 'W'},
                    {'P', 'A', 'F', 'M', 'Q'},
                    {'I', 'C', 'A', 'S', 'F'},
                    {'M', 'A', 'L', 'C', 'A'},
                    {'J', 'T', 'I', 'V', 'E'}},

                    {{'h', 'e', 'c', 'm', 'l'},
                    {'w', 'l', 'i', 'e', 'u'},
                    {'a', 'r', 'r', 's', 'n'},
                    {'s', 'i', 'i', 'o', 'r'}},

                    {{'C', 'Q', 'N', 'A'},
                    {'P', 'S', 'E', 'I'},
                    {'Z', 'A', 'P', 'E'},
                    {'J', 'V', 'T', 'K'}},

                    {{'O', 'Y', 'O', 'I'},
                    {'B', 'Y', 'N', 'M'},
                    {'K', 'D', 'A', 'R'},
                    {'C', 'I', 'M', 'I'},
                    {'Z', 'I', 'T', 'O'}}
                };
        String[] words = {"EDUCATIVE", "PACANS", "warrior", "SAVE", "DYNAMIC"};
        Boolean wordFounded = Boolean.FALSE;
        for(int i = 0; i < boards.length; i++) {
            System.out.println("For current board: ");
            printMatrix(boards[i]);
            wordFounded = wordFounded(words[i], boards[i]);
            if(wordFounded) {
                System.out.println("The word " + words[i] + " was founded in the board");
            } else {
                System.out.println("The word " + words[i] + " was not founded in the board");
            }

        }
    }

    /**
     * Checks if the given word can be found in the provided board.
     *
     * @param word the word to search for in the board
     * @param board the 2D character array representing the board
     * @return true if the word is found in the board, false otherwise
     */
    private Boolean wordFounded(String word, Character[][] board) {
        int characterIndex = 0;
        Boolean wordFounded = false;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
               if(characterFound(board,word,characterIndex,row, col,wordFounded)) {
                   return true;
               }
            } 
        }

        return false;
    }

    /**
     * Searches for a word in the board by checking each character recursively
     * @param board The 2D character board to search in
     * @param word The target word to find
     * @param characterIndex Current position in the word being checked
     * @param row Current row position in board
     * @param col Current column position in board
     * @param wordFounded Reference to track if entire word is found
     * @return true if current character path is valid, false otherwise
     */
    private Boolean characterFound(Character[][] board,
                             String word, 
                             int characterIndex, 
                             int row,
                             int col,
                             Boolean wordFounded) {
    Boolean characterFounded = false;
    
    // Define possible movement directions: right, down, left, up
    int[][] adjacentPositionToVisit = {{0,1}, {1,0}, {0,-1}, {-1,0}}; 

    // Success case: reached end of word
    if(characterIndex == word.length()) {
        return true;
    }

    // Boundary check: invalid board position
    if(areCoordsOutsideBoard(board,row, col)) {
        return false;
    }

    // Get next character to find
    Character currentCharacter = word.charAt(characterIndex);

    // If current position matches needed character
    if(isCharacterInCurrentCoords(board, row, col, currentCharacter)) {
        characterFounded = true;
        // Mark current position as visited
        board[row][col] = '*';
        
        int newCharacterIndex = characterIndex + 1;
        
        // Check if we've found the complete word
        if(newCharacterIndex == word.length()) { 
            wordFounded = Boolean.TRUE;
            return true;
        }

        // Try each possible direction
        for(int[] adjacentPosition: adjacentPositionToVisit) {
            // Calculate new position
            int newRow = row + adjacentPosition[0];
            int newCol = col + adjacentPosition[1];
            
            // Recursively search from new position
            if(characterFound(board,word,newCharacterIndex, newRow, newCol, wordFounded)) {
                // Restore current position
                board[row][col] = currentCharacter;
                characterFounded = true;
                
                // Exit if word is found
                if(wordFounded) {
                    break;
                }
                break;
            } else {
                characterFounded = false;
            }
        }

        // Backtrack if path was invalid
        if(!characterFounded) {
          board[row][col] = currentCharacter;
          characterFounded = false;
        }
     } 
    return characterFounded;
}

    /**
     * Checks if the given coordinates (x, y) are outside the boundaries of the board.
     *
     * @param board The 2D character array representing the board.
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return True if the coordinates are outside the board, false otherwise.
     */
    private Boolean areCoordsOutsideBoard(Character[][] board, int x, int y) {
        return ( x < 0 || y < 0 || x >= board[0].length || y >= board[0].length );
    }

    /**
     * Prints the given 2D character array (matrix) to the console.
     * Each element in the matrix is printed with a space in between,
     * and each row is printed on a new line.
     *
     * @param board the 2D character array to be printed
     */
    private void printMatrix(Character[][] board) {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }

    /**
     * Checks if the specified character is present at the given coordinates on the board.
     *
     * @param board The 2D array representing the board.
     * @param x The x-coordinate (row index) to check.
     * @param y The y-coordinate (column index) to check.
     * @param currentCharacter The character to compare with the board's character at the specified coordinates.
     * @return True if the character at the specified coordinates matches the given character, false otherwise.
     */
    private Boolean isCharacterInCurrentCoords(
                                                    Character[][] board,
                                                    int x, 
                                                    int y, 
                                                    Character currentCharacter
                                                   ) {
        return ( currentCharacter ==  board[x][y] );
    }



}


