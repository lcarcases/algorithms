import java.util.Arrays;
import java.util.Stack;

public class DfsMatrix {
    
    public void checkTestCases() {
        Integer[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
       
        Integer[] elementsMatrixInDfs =  dfsMatrix(matrix);

        System.out.println("DFS Matrix: " + Arrays.toString(elementsMatrixInDfs));
    }

    private Integer[] dfsMatrix(Integer[][] matrix) {
        Integer[] dfs = new Integer[matrix.length * matrix[0].length];
        Integer dfsIndex = 0;
        Boolean[][] visited = new Boolean[matrix.length][matrix[0].length];
        Stack<Integer[]> stack = new Stack<>();
        Boolean foundNextValidPosition = false;
        int i = 0;
        Integer row;
        Integer col;
        Integer newRow;
        Integer newCol;
        
        // Directions to move in the matrix: up, right, down, left
        // {x,y} = {col, row}
        Integer[][] positions = {
                                 {0,-1},
                                 {1,0},
                                 {0,1},
                                 {-1,0}
                                };
        // Initialize the visited matrix with false in all cells
        initVisitedMatrix(visited);
        // Start DFS from the first cell (0,0)
        stack.push(new Integer[]{0,0});
        
        // While stack is not empty, we are still trying to visit cells
        while (!stack.isEmpty()) {
            // Pop the last cell from the stack {row,col}
            Integer[] currentPos = stack.pop();
            // Get the row and column of the current cell
            row = currentPos[0];
            col = currentPos[1];
            // Mark it as visited
            visited[row][col] = true;
            // We add the current cell to the DFS array
            dfs[dfsIndex] = matrix[row][col];
            //If we have not visited all cells
            if(dfsIndex < dfs.length - 1) {
                // We increment the index to add the next cell
                dfsIndex++;
            }
            i = 0;
            foundNextValidPosition = false;
            // We try to find the next valid position in the matrix
            // from current cell in the order: up, right, down, left
            while (!foundNextValidPosition && i < positions.length) {
                // We get the new row and column to visit
                newRow = row + positions[i][1];
                newCol = col + positions[i][0];
                // If the new position is valid, we push it to the stack
                if(this.validPosition(newRow, newCol, matrix, visited)) {
                    foundNextValidPosition = true;
                    stack.push(new Integer[]{newRow, newCol});
                // If not valid position we try the next cell in the order (up, right, down, left)
                } else {
                    i++;                                                                                                                                           
                }
            }
            
        }
        
        // We return the DFS array with all elements visited
        return dfs;
    }

    // Check if the position is valid to visit 
    // by checking if it is inside the matrix limits and not visited
    private Boolean validPosition(Integer row, Integer col, Integer[][] matrix, Boolean[][] visited) {
        return ( 
                isInsideMatrixLimits(row, col, matrix) &&
                !isVisited(row, col,visited)
               );
    }

    // Check if the position is inside the matrix limits
    private Boolean isInsideMatrixLimits(Integer row, Integer col, Integer[][] matrix) {
        return ( 
                (row >= 0 && row < matrix.length ) && 
                (col >= 0 && col < matrix[0].length) 
               );
    }

    // Check if the position is already visited
    private Boolean isVisited( Integer row, Integer col,Boolean[][] visited) {
        return visited[row][col];
    }

    // Initialize the visited matrix with false in all cells
    private void initVisitedMatrix(Boolean[][] visited) {
        for(int i = 0; i < visited.length; i++) {
            for(int j = 0; j < visited[i].length; j++) {
                visited[i][j] = false;
            }
        }
    }
}
