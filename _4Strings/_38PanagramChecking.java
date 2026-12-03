// You are given a string s. You need to find if the string is a panagram or not.
// A panagram contains all the letters of english alphabet at least once.

// Input: s = "Thequickbrownfoxjumpsoverthelazydog"
// Output: 1

import java.util.HashSet;

public class _38PanagramChecking {
    public static void main(String[] args) {
        String S = "Thequickbrownfoxjumpsoverthelazydog";
        System.out.println(isPanagram(S));
    }

    public static boolean isPanagram(String S) {
        HashSet<Character> letters = new HashSet<>();
        S = S.toLowerCase();

        for (char ch : S.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                letters.add(ch);
            }
        }
        if (letters.size() == 26) {
            return true;
        }
        return false;
    }
}
