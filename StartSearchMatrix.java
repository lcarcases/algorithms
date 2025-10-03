import java.util.Arrays;
import java.util.HashMap;

public class StartSearchMatrix {
    
    public void checkTestCases() {
        Integer[][] matrix = {
                              {2, 0, 1, 1, 2},
                              {1, 0, 2, 1, 2},
                              {0, 1, 0, 2, 1},
                              {0, 2, 1, 0, 1}
                             };
        Integer[] pattern = {2,1,0,2};
        HashMap<String,Integer[]> result = searchPatternMatrix(matrix, pattern);
        if(result != null) {
            String startCoords = Arrays.toString(result.get("startCoords"));
            String direction = getDirection(result.get("direction"));
            System.out.println("The pattern was found in the matrix at starting position: " + startCoords + " in direction of: " + direction);
        } else {
            System.out.println("The pattern was not found in the matrix");
        }

    }

    private String getDirection(Integer[] direction) {
          String result = "";
          if(direction[0] == 0 && direction[1] == -1) {
             result = "Top";
          }
          if(direction[0] == 1 && direction[1] == -1) {
             result = "Diagonal Top Right";
          }
          if(direction[0] == 1 && direction[1] == 0) {
             result = "Right";
          }
          if(direction[0] == 1 && direction[1] == 1) {
             result = "Diagonal Bottom Right";
          }
          if(direction[0] == 0 && direction[1] == 1) {
             result = "Bottom";
          }
          if(direction[0] == -1 && direction[1] == 1) {
             result = "Diagonal Bottom Left";
          }
          if(direction[0] == -1 && direction[1] == 0) {
             result = "Left";
          }
          if(direction[0] == -1 && direction[1] == -1) {
             result = "Diagonal Top Left";
          }

          return result;
    }

    private HashMap<String,Integer[]> searchPatternMatrix(Integer[][] matrix, Integer[] pattern) {
        
      HashMap<String,Integer[]> result = new HashMap<>();
      Integer pointer = 0;
      Boolean patternMatch = false;
      Integer[][] directions = {
                               {0, -1},
                               {1, -1},
                               {1, 0},
                               {1, 1},
                               {0, 1},
                               {-1, 1},
                               {-1, 0},
                               {-1, -1}
                             };
      Integer[] direction;
      Integer nextRow;
      Integer nextCol;

      for(int row = 0; row < matrix.length; row++) {
         for(int col = 0; col < matrix[row].length; col++) {
             pointer = 0;
             if(matrix[row][col].equals(pattern[pointer])) {
                patternMatch = true;
                pointer++;  
                for(int dir = 0; dir < directions.length; dir++) {
                     patternMatch = true;
                     direction = directions[dir];
                     nextRow = row;
                     nextCol = col;
                     while(patternMatch) {
                        if (validPosition(nextRow + direction[1], nextCol + direction[0], matrix)) {
                           nextRow = nextRow + direction[1];
                           nextCol = nextCol + direction[0];
                           if(matrix[nextRow][nextCol].equals(pattern[pointer])) {
                              if (pointer == pattern.length -1) {
                                 result.put("startCoords", new Integer[]{row, col});
                                 result.put("direction",direction);
                                 return result;
                              }
                              pointer++;
                           } else {
                              patternMatch = false;
                           }
                        } else {
                           patternMatch = false;
                        } 
                     }
                 }
             }
         } 
      }
      
      return result;
    }

    private Boolean validPosition(Integer row, Integer col, Integer[][] matrix) {
        if(row < 0 || row >= matrix.length || col < 0 || col >= matrix[row].length) {
            return false;
        }
        return true;
    }
}
