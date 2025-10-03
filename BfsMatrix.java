
import java.util.ArrayDeque;
import java.util.Arrays;

public class BfsMatrix {
    
    public void checkTestCases() {
        Integer[][] matrix = {
            {1,  2,   3,  4},
            {5,  6,   7,  8},
            {9,  10, 11, 12},
            {13, 14, 15, 16}
        };
        
        Integer[] elementsMatrixInBfs = bfsMatrix(matrix);

        System.out.println("BFS Matrix: " + Arrays.toString(elementsMatrixInBfs));
    }

    private Integer[] bfsMatrix(Integer[][] matrix) {
        Integer[] bfs = new Integer[matrix.length * matrix[0].length];
        // Visited matrix to keep track of visited cells
        Boolean[][] visited = new Boolean[matrix.length][matrix[0].length];
        // Directions to move in the matrix: up, right, down, left
        Integer[][] positions = {
                                 {0,-1},
                                 {1, 0},
                                 {0, 1},
                                 {-1,0}
                                };
        // We use a queue to store the cells to be visited
        ArrayDeque<Integer[]> queue = new ArrayDeque<Integer[]>();
        Integer currentRow = 0;
        Integer currentCol = 0;
        // Start adding the first cell to the queue 
        queue.add(new Integer[]{currentRow, currentCol}); 
        // Initialize the visited matrix with false in all cells
        initVisitedMatrix(visited);
        Integer bfsIndex = 0; 
        Integer[] currentCoords;
        // While queue is not empty, we are still trying to visit cells
        while(!queue.isEmpty()) {
          // Remove the first cell from the queue {row,col}
          currentCoords = queue.removeFirst();
          // Get the row and column of the current cell
          currentRow = currentCoords[0];
          currentCol = currentCoords[1];
          // if not visited, we add it to the BFS array
          // and mark it as visited
          if(!visited[currentRow][currentCol]) {
            // We add the current cell to the BFS array
            bfs[bfsIndex] = matrix[currentRow][currentCol];
            // Mark it as visited
            visited[currentRow][currentCol] = true;
            // If we have not visited all cells
            if(bfsIndex < bfs.length - 1) {
                bfsIndex++;
            }
          }
          // We check all adjacents cells to the current cell
          for(int i = 0; i < positions.length; i++) {
            // We get adjacent cell coordinates
            Integer newRow = currentRow + positions[i][1];
            Integer newCol = currentCol + positions[i][0];
            // We check if the new cell is valid (in bounds matrix and not visited)
            if(this.validPosition(newRow,newCol, matrix, visited)) {
                // If valid, we add it to the queue
                queue.add(new Integer[]{newRow, newCol});
            }
          }
        }    
        // We return the BFS array                  
        return bfs;
    }

    // Initialize the visited matrix with false in all cells
    private void initVisitedMatrix(Boolean[][] visited) {
        for (int i = 0; i < visited.length; i++) {
            for (int j = 0; j < visited[i].length; j++) {
                visited[i][j] = false;
            }
        }
    }

    // Check if the position is valid (in bounds matrix and not visited)
    private Boolean validPosition(Integer row, Integer col, Integer[][] matrix, Boolean[][] visited) {
        return (row >= 0 && 
                row < matrix.length && 
                col >= 0 && 
                col < matrix[0].length && 
                !visited[row][col]
              );
    }
}
