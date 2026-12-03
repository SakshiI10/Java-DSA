// Given a string S, check whether it can be converted into the string "hello" by deleting some characters from it.
// Note : S can have both uppercase and lowercase letters.

// Input:
// S = "bbbbbxxhhelllllooudd"
// Output: 1

public class _37MsgDecoding {
    public static void main(String[] args) {
        String S = "bbbbbxxhhelllllooudd";
        System.out.println(decode(S));
    }

    public static boolean decode(String S) {
        String target = "hello";
        int i = 0;

        for (char ch : S.toCharArray()) {
            if (i < target.length() && ch == target.charAt(i)) {
                i++;
            }
        }

        return i == target.length();
    }
}
