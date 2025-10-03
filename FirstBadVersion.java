import java.util.*;

/*
 * The latest version of a software product fails the quality check. 
 * Since each version is developed upon the previous one, 
 * all the versions created after a bad version are also considered bad.
 * Suppose you have n versions with the IDs [1,2,...,n]
 * ,and you have access to an API function that returns TRUE 
 * if the argument is the ID of a bad version.

 *  Find the first bad version that is causing all the later ones to be bad. 
 *  Additionally, the solution should also return the number of API calls made 
 *  during the process and should minimize the number of API calls too.
 * 
 *  Solution: 
 * 
 *  We use binary search to find the first bad version.
 * 
 *  Example: 
 * 
 *  For versions [38,13,29,40,23] and first bad versions [28,10,10,28,19]
 *  we get the following results:
 * 
 *  For current version: 38 the first bad version is: 28 and the total check of bad version is: 6
 *  For current version: 13 the first bad version is: 10 and the total check of bad version is: 4
 *  For current version: 29 the first bad version is: 10 and the total check of bad version is: 5
 *  For current version: 40 the first bad version is: 28 and the total check of bad version is: 5
 *  For current version: 23 the first bad version is: 19 and the total check of bad version is: 4
 * 
 */

public class FirstBadVersion {

    public void checkTestCases() {
         // Software versions
         int[] versions = new int[]{38,13,29,40,23};
         // First bad versions
         int[] firstBadVersions = new int[]{28,10,10,28,19};
         Map<String,Integer> result = new HashMap<String,Integer>();

         for(int i = 0; i < versions.length; i++) {
             result = getFirstBadVersion(versions[i],firstBadVersions[i]);
             System.out.println("For current version: " + versions[i] + " the first bad version is: " + result.get("firstBadVersion") + " and the total check of bad version is: " + result.get("totalChecksBadVersion"));
         }
    }

    private Map<String,Integer> getFirstBadVersion(int version, int firstBadVersion) {
        // We init leftPointer to 1 (first version or commit)
        int leftPointer = 1;
        // We init rightPointer to the last version or commit
        int rightPointer = version;
        // We init middlePointer to the middle of the versions or commits
        int middlePointer = (leftPointer + rightPointer) / 2;
        int totalChecksBadVersion = 0;

        Map<String, Integer> result = new HashMap<String, Integer>();
        // We init the first Bad Version to -1
        result.put("firstBadVersion", -1);
        // We init the total checks of bad version to 0
        result.put("totalChecksBadVersion", 0);

        // We iterate until leftPointer is less or equal to rightPointer
        while (leftPointer <= rightPointer) {
          // If the middlePointer is greater or equal to the first bad version
          if(middlePointer >= firstBadVersion) {
              // We update the first bad version
              result.put("firstBadVersion", middlePointer);
              // We increment and update the total checks of bad version
              totalChecksBadVersion = result.get("totalChecksBadVersion") + 1;
              result.put("totalChecksBadVersion", totalChecksBadVersion);
              // We move our rightPointer to the left acotaing the search space
              rightPointer = middlePointer - 1;
          } else {
              // We move our leftPointer to the right acotaing the search space
              leftPointer = middlePointer + 1;
              // We increment and update the total checks of bad version
              totalChecksBadVersion += 1;
              result.put("totalChecksBadVersion", totalChecksBadVersion);
          }
          // We update the middlePointer
          middlePointer = (leftPointer + rightPointer) / 2;
        }

        // We return the result
        return result;
      
    } 
}
