import java.util.*;

/**
 * Given an input string, word, return all possible permutations 
 * of the string.
 * 
 * Algorithm pattern: Subsets
 * 
 *               abc (initPosition = 0)
           /      |       \
       abc       bac      cba
      /   \      /   \     /   \
   abc   acb  bac   bca  cba   cab

Step-by-Step Execution
Start with "abc"

Swap 'a' with 'a' → "abc"
Swap 'a' with 'b' → "bac"
Swap 'a' with 'c' → "cba"
Recurse with initPosition = 1

Swap 'b' with 'b' → "abc"
Swap 'b' with 'c' → "acb"
Recurse with initPosition = 2

No more swaps, store "abc" and "acb" in permutations.
Backtrack and continue to get "bac", "bca", "cba", "cab".
 */

public class Permutations {
     public void checkTestCases() {
        // Words to permute
        String[] inputsWords = {"abcd","bad", "ab"};
        for (String inputWord : inputsWords) {
           ArrayList<String> permutations = new ArrayList<String>();
           permutate(inputWord, 0, permutations);
           System.out.println("Permutations of " + inputWord + " are: " + permutations);
        }
     }

     /**
      * Permutate the word
      * @param word
      * @param initPosition
      * @param permutations
      */
     private void permutate(String word,int initPosition, ArrayList<String> permutations) {

       String newWord;
       
       // Base Case.If we have reached the end of the word, 
       // a full permutation has been formed and we add it
       // to permutations.
       if(initPosition == word.length()-1 ) {
          permutations.add(word);
          return;
       }

 
       for(int i = initPosition; i < word.length(); i++) {
           newWord = swapLetters(word, initPosition, i);
           permutate(newWord, initPosition + 1, permutations);
       }
       
     }

     private String swapLetters(String word, int first, int second) {
         if(first != second) {
            char[] wordArray = word.toCharArray();
            char temp = wordArray[first];
            wordArray[first] = wordArray[second];
            wordArray[second] = temp;
            return String.valueOf(wordArray);
         }
         return word;
        }
}

