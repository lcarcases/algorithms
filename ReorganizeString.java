import java.util.*;
import java.util.stream.Collectors;

/**
 * Given a string, str, rearrange it so that any two adjacent 
 * characters are not the same. If such a reorganization of the characters is possible, output any possible valid arrangement. Otherwise, return an empty string.
 * 
 * Example 1:
 * 
 * Input: str = "aaabc"
 * Output: "abaca"
 * 
 * Example 2:
 * 
 * Input: str = "aaab"
 * Output: ""
 * 
 * Algorithm pattern: Top K elements
 */

public class ReorganizeString {

  private HashMap<Character, CharOccurrences> charCountMap;
  PriorityQueue<CharOccurrences> maxHeap;

  public ReorganizeString() {
        // Initialize maxHeap with a custom comparator (order in descending order by character occurrences)
        maxHeap = new PriorityQueue<CharOccurrences>(
               new Comparator<CharOccurrences>() {
                    @Override
                     public int compare(CharOccurrences o1, CharOccurrences o2) {
                         // Order by occurrences in descending order (max heap)
                         return o2.getOccurrences() - o1.getOccurrences();
                     }
               }
        );
  }

  public void checkTestCases() {
         String[] inputs = {
             "programming",
             "hello",
             "fofjjb",
             "abbacdde",
             "aba",
             "awesome",
             "aaab",
             "aab"
         };

         String result;

        // Check all test cases
        for(String input : inputs) {
           result = reorganizeString(input);
           if (result == null) {
               System.out.println("No solution for: " + input);
           } else {
               System.out.println("Solution for: " + input + " is: " +                                   result);
           }
        }
  }

  /**
   * Reorganize the string so that no two 
   * adjacent characters are the same
   * @param s
   * @return
   */
  public String reorganizeString(String s) {
        // Store the reorganized string
        ArrayList<Character> reorganizedString = new ArrayList<Character>();
        CharOccurrences lastCharOccurrenceInserted;
        CharOccurrences currentCharOccurrence;

        // Count occurrences by letter
        countLetters(s);
        // Fill maxHeap
        fillMaxHeap();
        // Get top element from maxHeap
        lastCharOccurrenceInserted = maxHeap.poll();
        // Add top element maxHeap to the reorganized string
        reorganizedString.add(lastCharOccurrenceInserted.getLetter());
        // Decrease occurrences of the last element inserted to the reorganized string
        lastCharOccurrenceInserted.decreaseOccurrences();
        // While maxHeap is not empty
        while (!maxHeap.isEmpty()) {
           // Get top element from maxHeap 
           currentCharOccurrence = maxHeap.poll();
           // Add top element maxHeap to the reorganized string
           reorganizedString.add(currentCharOccurrence.getLetter());
           // Decrease occurrences of the last element inserted to the reorganized string
           currentCharOccurrence.decreaseOccurrences();
           // Reinsert to the tree only if still has occurrences
           if(lastCharOccurrenceInserted.getOccurrences() > 0) {
              maxHeap.add(lastCharOccurrenceInserted);
           }
           lastCharOccurrenceInserted = currentCharOccurrence;
        }

        // Means i can't reorganize the string withouth consecutive letters
        if(lastCharOccurrenceInserted.getOccurrences() > 0) {
           return null;
        }

         // Convert ArrayList<Character> to String
         StringBuilder sb = new StringBuilder();
         for (Character ch : reorganizedString) {
             sb.append(ch);
         }

         return sb.toString();
  }

  // In a hashMap count the occurrences of each letter
  private void countLetters(String s) {
       CharOccurrences charOccurrence;
       Character letter;
       charCountMap = new HashMap<Character,CharOccurrences>();
       for(int i = 0; i < s.length(); i++) {
          letter = s.charAt(i);
          // If letter already in hashMap, increment occurrences
          if(charCountMap.containsKey(letter)) {
             charOccurrence = charCountMap.get(letter);
             charOccurrence.addOccurrences();
          // It's the first time we see this letter
          } else {
             charOccurrence = new CharOccurrences(letter, 1);
             charCountMap.put(letter, charOccurrence);
          }
       }
  }

  /*
   * Fill maxHeap with the occurrences of each letter
   */
  private void fillMaxHeap() {
        Character letter;
        Character[] letters = charCountMap.keySet().toArray(new Character[0]);
        CharOccurrences charOccurrence;
        for(int i = 0; i < charCountMap.size(); i++) {
           letter = letters[i];
           charOccurrence = charCountMap.get(letter);
           maxHeap.add(charOccurrence);
        }
  }
}

/*
 * Class to store the occurrences of each letter
 */
class CharOccurrences {
     private Character letter;
     private Integer occurrences;

     public CharOccurrences(Character letter, Integer occurrences) {
        this.letter = letter;
        this.occurrences = occurrences;
     }

     public Character getLetter() {
        return letter;
     }

     public Integer getOccurrences() {
        return occurrences;
     }

     public void addOccurrences() {
        this.occurrences++;
     }

     public void decreaseOccurrences() {
        this.occurrences--;
     }
}