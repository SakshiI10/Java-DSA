// Given a string S, the task is to change the complete string to Uppercase or Lowercase depending upon the case for the first character.

// Input: S = "abCD"
// Output: abcd

public class _34ChangeTheStr {
    public static void main(String[] args) {
        String S = "abCD";
        System.out.println(changeCase(S));
    }

    public static String changeCase(String s) {
        char ch = s.charAt(0);

        if (Character.isLowerCase(ch)) {
            return s.toLowerCase();
        } else {
            return s.toUpperCase();
        }
    }
}
