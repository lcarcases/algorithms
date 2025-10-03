import java.util.HashSet;
import java.util.Arrays;
import java.util.List;

/*
 * Given a string, dna, that represents a DNA subsequence, and a number 
 * k, return all the contiguous subsequences (substrings) of length 
 * k that occur more than once in the string. The order of the returned
 * subsequences does not matter. If no repeated substring is found, 
 * the function should return an empty set.
 * 
 * The DNA sequence is composed of a series of nucleotides abbreviated
 * as A,C,G, and T. For example, ACGAATTCCG is a DNA sequence. 
 * When studying DNA, it is useful to identify repeated sequences in it.
 * 
 * Example:
 * 
 * K = 3
 * DNA = G,A,G,T,C,A,C,A,G,T,A,G,T,T,C,A
 * 
 * The secuence AGT is repeated 3 times 
 * and secuence TCA 2 time.
 * 
 * 
 * Algorithm Pattern: Sliding Window
 */

public class RepeatedDNASecuence {

  public void checkTestCases() {
     HashSet<String> repeatedSequence;
     // We define our DNAs
     List<String> dnaSequences = Arrays.asList("ACGT", "AGACCTAGAC", "AAAAACCCCCAAAAACCCCCC","GGGGGGGGGGGGGGGGGGGGGGGGG", "TTTTTCCCCCCCTTTTTTCCCCCCCTTTTTTT", "TTTTTGGGTTTTCCA",
"AAAAAACCCCCCCAAAAAAAACCCCCCCTG", "ATATATATATATATAT");
    // We define secuences sizes
    List<Integer> sequenceSizes = Arrays.asList(3, 3, 8, 12, 10, 14, 10, 6);

    for (int i = 0; i < dnaSequences.size(); i++) {
       repeatedSequence = getRepeatedDNASequence(dnaSequences.get(i),sequenceSizes.get(i));
       System.out.println("For sequence: " + dnaSequences.get(i) + " and sequence size: " + sequenceSizes.get(i) + " repeated sequence are: " + repeatedSequence);
      
    }

  }

  /*
   * Identify and return Repeated DNA secuences
   */
  public HashSet<String> getRepeatedDNASequence(String dnaSequence,Integer secuenceSize) {
    
    HashSet<String> result = new HashSet<String>();
    // Hashset to store all DNA secuences founded
    HashSet<String> adnSequences = new HashSet<String>();
    // We init our first sliding window range
    Integer leftPointer = 0;
    Integer rightPointer = secuenceSize;
    // While not reach end of DNA sequence
    while(rightPointer < dnaSequence.length()) {
         // Get the subsecuence
         String  subSecuence = dnaSequence.substring(leftPointer, rightPointer);
          // If we found the secuence we add it to the result
         if(adnSequences.contains(subSecuence)) {
             result.add(subSecuence);
         // If not we add it to the hashset
         } else {
             adnSequences.add(subSecuence);
         }
         // Move forward the sliding window
         leftPointer++;
         rightPointer++;
    }
    
    return result;
    
  }
}