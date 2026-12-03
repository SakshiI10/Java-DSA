// You are given a string s consisting of multiple words. You need to count the total words in the string. Words are separated by a single space.
// Note: It is guaranteed that the last character of the given string is not a white space.

// Input: s = "Geeks"
// Output: 1
// Input: s = "World is hello"
// Output: 3

public class _35CountWordsInStr {
    public static void main(String[] args) {
        String s = "World is hello";
        System.out.println(countWords(s));
    }

    public static int countWords(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isWhitespace(s.charAt(i))) {
                continue;
            }

            if (i == 0 || Character.isWhitespace(s.charAt(i - 1))) {
                count++;
            }
        }

        return count;
    }
}