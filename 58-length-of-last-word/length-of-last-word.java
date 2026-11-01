class Solution {
    public int lengthOfLastWord(String s) {
        /*
     String[] words = s.trim().split("\\s+");
        String lastWord = words[words.length - 1];
        return lastWord.length();
        */

        int i = s.length() - 1;
        int count = 0;
        // Skip spaces at the end
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        // Count the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }
        return count;   
    }
}