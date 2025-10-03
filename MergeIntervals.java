import java.util.*;

/**
 * We are given an array of closed intervals, intervals, where each 
 * interval has a start time and an end time. 
 * The input array is sorted with respect to the start times 
 * of each interval. For example, intervals = [ [1,4], [3,6], [7,9] ]
 * is sorted in terms of start times 1, 3, 7.
 * 
 * Your task is to merge the overlapping intervals and return a 
 * new output array consisting of only the non-overlapping intervals.
 * [ [1,6], [7,9] ]
 */

public class MergeIntervals {

  public void checkTestCases() {
       Integer[][][] intervals = {
           {{1, 5}, {3, 7}, {4, 6}},
           {{1, 5}, {4, 6}, {6, 8}, {11, 15}},
           {{3, 7}, {6, 8}, {10, 12}, {11, 15}},
           {{1, 5}},
           {{1, 9}, {3, 8}, {4, 4}},
           {{1, 2}, {3, 4}, {8, 8}},
           {{1, 5}, {1, 3}},
           {{1, 5}, {6, 9}},
           {{0, 0}, {1, 18}, {1, 3}}
       };

      for (int i = 0 ; i < intervals.length; i++) {
            ArrayList<ArrayList<Integer>> mergedIntervals = this.mergeIntervals(intervals[i]);
            System.out.println("For array: " + Arrays.deepToString(intervals[i]) + " merged intervals are: " + mergedIntervals.toString());
      }   
  }

  public ArrayList<ArrayList<Integer>> mergeIntervals(Integer[][]  intervals) {
      ArrayList<ArrayList<Integer>> mergedIntervals = new ArrayList<ArrayList<Integer>>();
       Integer leftCurrentInterval;
       Integer rightCurrentInterval;
       Integer rightLastInterval;
       Integer posLastInterval;

      // Convert first interval array to ArrayList
      ArrayList<Integer> currentInterval = new ArrayList<Integer>(Arrays.asList(intervals[0]));

      // Put first interval on result list of merged intervals
      mergedIntervals.add(currentInterval);

      // Iterate over the rest of intervals (from second to last)
      for(int i = 1; i < intervals.length; i++) {
          currentInterval = new ArrayList<Integer>(Arrays.asList(intervals[i]));
          // Get last interval in the merged intervals list
          posLastInterval = mergedIntervals.size() - 1;
          // Get second element of last interval
          rightLastInterval = mergedIntervals.get(posLastInterval).get(1);
          // Get first and second element of current interval
          leftCurrentInterval = currentInterval.get(0);
          rightCurrentInterval = currentInterval.get(1);
          // Check if current interval overlap last interval inserted in the mergedIntervals list
          // |--------------| (Last inserted interval)
          //              |------| (Current interval)
          if(leftCurrentInterval <= rightLastInterval) {
              if(rightCurrentInterval > rightLastInterval) {
                  // Set second element of the last interval to the second element of the current interval
                  mergedIntervals.get(posLastInterval).set(1,rightCurrentInterval);
              }
          // |--------------| (Last inserted interval)
          //                  |------| (Current interval)
          } else {
              // Add current interval to the result list because not overlapped the last one in result list
              mergedIntervals.add(currentInterval);
          }
          
      }
      
      return mergedIntervals;
  }
}