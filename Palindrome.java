public class Palindrome {

    public void checkTestCases() {
       String[] testCases = {"RACEACAR", "A", "ABCDEFGFEDCBA","ABC", "ABCBA", "ABBA", "RACEACAR"}; 
       String isPalindrome;
       for (String testCase : testCases) {
          isPalindrome = this.isPalindrome(testCase) ? " is a palindrome" : " is not a palindorme";
          System.out.println(testCase + isPalindrome);
       }
    }
   
    public boolean isPalindrome(String text) {
       boolean isPalindrome = true;
       int leftPointer = 0;
       int rightPointer = text.length() - 1;
 
       while (leftPointer < rightPointer && isPalindrome) {
          if(text.charAt(leftPointer) == text.charAt(rightPointer)) 
          {
            leftPointer++;
            rightPointer--;
          } else {
            isPalindrome = false;
          }
       }
 
       return isPalindrome;
    }
 }