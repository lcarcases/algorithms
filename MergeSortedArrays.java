import java.util.*;

/**
 * Given two sorted integer arrays, nums1 and nums2, 
 * and the number of data elements in each array, 
 * m and n, implement a function that merges the second 
 * array into the first one. You have to modify nums1 in place.
 * 
 * Note: Assume that nums1 has a size equal to m+n, 
 * meaning it has enough space to hold additional elements from 
 * nums2
 * 
 * Example: 
 *    m = {23, 33, 35, 41, 44, 47, 56, 91, 105, 0, 0, 0, 0, 0, 0}
 *    n = {32, 49, 50, 51, 61, 99}
 * 
 *    Output: {23, 32, 33, 35, 41, 44, 47, 49, 50, 51, 56, 61, 91, 99, 105}
 * 
 * Algorithm pattern: K-way merge
 */

public class MergeSortedArrays {

  public void checkTestCases() {
    // We init nums1 with zeros to have enough space 
    // to hold additional elements from nums2
    int[][] nums1 = {
       {23, 33, 35, 41, 44, 47, 56, 91, 105, 0, 0, 0, 0, 0, 0},
       {1, 2, 0},
       {1, 1, 1, 0, 0, 0, 0},
       {6, 0, 0},
       {12, 34, 45, 56, 67, 78, 89, 99, 0}
     };
    
    // We init nums2 with zeros to have enough space
    int[][] nums2 = {
       {32, 49, 50, 51, 61, 99},
       {7},
       {1, 2, 3, 4},
       {- 45, -99},
       {100}
       };

    // We defines m and n as the number of data elements in each array
    int[] totalsFirstArray = {9, 2, 3, 1, 8};
    int[] totalsSecondArray = {6, 1, 4, 2, 1};
    int[] mergedArray;
    int totalFirstArray;
    int totalSecondArray;
    
    for(int i = 0; i < nums1.length; i++) {
      totalFirstArray = totalsFirstArray[i];
      totalSecondArray = totalsSecondArray[i];
      System.out.println("The union of arrays " + Arrays.toString(nums1[i]) + " and " + Arrays.toString(nums2[i]) + " is: ");
      mergedArray = this.mergeSortedArrays(nums1[i], nums2[i], totalFirstArray,totalSecondArray);
      System.out.println(Arrays.toString(mergedArray));
    }
  }

  /**
   * Merge two sorted arrays
   * @param firstArray
   * @param secondArray
   * @param totalFirstArray (m)
   * @param totalSecondArray (n)
   * @return
   */
  public int[] mergeSortedArrays(int[] firstArray, int[] secondArray, int totalFirstArray, int totalSecondArray) {

    // We define a pointer p to the last element of the merged array
    int p  = (totalFirstArray + totalSecondArray) - 1;
    // We define two pointers p1 and p2 to the last element 
    // of the first and second arrays
    int p1 = totalFirstArray - 1;
    int p2 = totalSecondArray - 1;

    // We iterate backwards through the first and second arrays
    while(p1 >= 0 && p2 >= 0) {
      // If the current element in the first array is greater than the current element in the second array
      if(firstArray[p1] > secondArray[p2]) {
        // We assign the element in the first array to empty space in the merged array
        firstArray[p] = firstArray[p1];
        // We decrement p and p1 pointer
        p--;
        p1--; 
        // If the current element in the second array is greater than the current element in the first array 
      } else {
        // We assign the element in the second array to empty space in the merged array
        firstArray[p] = secondArray[p2];
        // We decrement p and p2 pointer
        p--;
        p2--;
      }
    }

    // if fisnish all elements in first array and
    // still second array has elements
    if(p1 < 0) {
       // We iterate backwards over remaining element the second array
       while (p2 >= 0) {
         // We assign the element in the second array to empty space in the merged array
         firstArray[p] = secondArray[p2];
         // We decrement p and p2 pointer
         p--;
         p2--;
       }
    }

    // We return the merged array
    return firstArray;
  }
}