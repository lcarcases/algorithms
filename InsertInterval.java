import java.util.*;

/*
 * You are given a list of non-overlapping intervals sorted by their start times, 
 * and a new interval. Your task is to insert the new interval into the list and merge 
 * any overlapping intervals.
 * 
 * Example: 
 * Existing intervals: [[1, 2], [3, 5], [6, 8]]
 * New interval: [5, 7]
 * Result: [[1, 2], [3, 8]]
 * 
 * Existing intervals: [[1, 3], [5, 7], [10, 12]]
 * New interval: [8, 9]
 * Result: [[1, 3], [5, 7], [8, 9], [10, 12]]
 * 
 * Pattern category: Merge Intervals 
 * 
 */

public class InsertInterval {
     public void checkTestCases() {
          Integer[][] newIntervals = {
                                  {5, 7},
                                  {8, 9},
                                  {10, 12},
                                  {1, 3},
                                  {1, 10}
                                 };

          Integer[][][] existingIntervals = {
                                         {{1, 2}, {3, 5}, {6, 8}},
                                         {{1, 3}, {5, 7}, {10, 12}},
                                         {{8, 10}, {12, 15}},
                                         {{5, 7}, {8, 9}},
                                         {{3, 5}}
                                        };

          for (int i = 0 ; i < existingIntervals.length; i++) {
               ArrayList<ArrayList<Integer>> upgradedIntervals = this.insertInterval(existingIntervals[i], newIntervals[i]);
               System.out.println("Inserting interval: " + Arrays.deepToString(newIntervals[i]) + " into existing intervals: " + Arrays.deepToString(existingIntervals[i]) + " result is: " + upgradedIntervals.toString());
               
          }
     }

     private ArrayList<ArrayList<Integer>> insertInterval(Integer[][] intervals, Integer[] newInterval) {
          ArrayList<ArrayList<Integer>> result = new ArrayList<ArrayList<Integer>>();
          Boolean newIntervalIsInserted = false;
          Integer[] currentInterval;
          Integer firstCurrentInterval;
          Integer lastCurrentInterval;
          Integer firstNewInterval;
          Integer lastNewInterval;
          Integer firstToInsert;
          Integer lastToInsert;
          ArrayList<Integer> lastResultInterval;
          Boolean insertBothExtremeNewInterval = false;
          Integer firstLastIntervalResult;
          Integer endLastIntervalResult;
          // Iterate over existing intervals
          for (int i = 0; i < intervals.length; i++) {
               currentInterval = intervals[i];
               // Get first and last element of current interval
               firstCurrentInterval = currentInterval[0];
               lastCurrentInterval = currentInterval[1];
               // If new interval is not inserted yet
               if (!newIntervalIsInserted) {
                    // Get first and last element of new interval
                    firstNewInterval = newInterval[0];
                    lastNewInterval = newInterval[1];
                    // Verfiy if interval to insert start before current interval
                    if (firstNewInterval <= firstCurrentInterval) {
                         // We update first element of new interval to be inserted to the first element of new interval
                         firstToInsert = firstNewInterval;
                         // Verify if current interval overlap with interval to insert
                         if (firstCurrentInterval <= lastNewInterval) {
                              // We get the greater element between last element of current interval and last element of new interval
                              lastToInsert = getGreater(lastCurrentInterval, lastNewInterval);
                         } else {
                              // If there is no overlapping we insert the last element of new interval
                              lastToInsert = lastNewInterval;
                              insertBothExtremeNewInterval = true;
                         }
                         // We set the flag to true to indicate that new interval was inserted
                         newIntervalIsInserted = true;
                    // interval to insert start after current interval
                    } else {
                         // We update first element of new interval to be inserted to the first element of current interval
                         firstToInsert = firstCurrentInterval;
                         // Verify if interval to insert overlap with current interval
                         if (firstNewInterval <= lastCurrentInterval) {
                              // We get the greater element between last element of current interval and last element of new interval
                              lastToInsert = getGreater(lastNewInterval, lastCurrentInterval);
                              // We set the flag to true to indicate that new interval was inserted
                              newIntervalIsInserted = true;
                         // if no overlapping
                         } else {
                              // We update last element of new interval to be inserted with the last element of current interval
                              lastToInsert = lastCurrentInterval;
                         }
                    }
                    // We insert the new interval
                    result.add(new ArrayList<Integer>(Arrays.asList(firstToInsert, lastToInsert)));
                    // Cover the case in which new interval is inserted withouth modifications and we
                    // insert in the same iteration the current interval in order to dont be left out. 
                    if(insertBothExtremeNewInterval) {
                       result.add(new ArrayList<Integer>(Arrays.asList(firstCurrentInterval,lastCurrentInterval)));
                    }
               // If new interval is already inserted
               } else {
                    // We get the interval inserted
                    lastResultInterval = result.get(result.size() - 1);
                    // Get first and last element of interval inserted
                    firstLastIntervalResult = lastResultInterval.get(0);
                    endLastIntervalResult = lastResultInterval.get(1);
                    // Verfify overlapping after inserting new interval
                    if(firstCurrentInterval <= endLastIntervalResult) {
                         // We get the greater element between last element of current interval and last element of interval inserted
                         lastToInsert = getGreater(lastCurrentInterval, endLastIntervalResult);
                         // We update the last element of interval inserted
                         lastResultInterval.set(1, lastToInsert);
                    // If there is no overlapping
                    } else {
                         // We update first and last element of interval to insert
                         firstToInsert = firstCurrentInterval;
                         lastToInsert = lastCurrentInterval;
                         result.add(new ArrayList<Integer>(Arrays.asList(firstToInsert, lastToInsert)));
                    }
               }
          }

          return result;
     }

     private Integer getGreater(Integer first, Integer second) {
          if (first >= second) {
               return first;
          } else {
               return second;
          }
     }
}