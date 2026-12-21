// Given two strings s1 and s2. Return true if the string s2 can be obtained by rotating (in any direction) string s1 by exactly 2 places, otherwise, false.

// Input: s1 = "amazon", s2 = "azonam"
// Output: true

public class _43StringRotatedBy2Place {
    public static void main(String[] args) {
        String s1 = "amazon";
        String s2 = "azonam";
        System.out.println(isRotated(s1, s2));
    }

    public static boolean isRotated(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int n = s1.length();
        if (n < 2) {
            return s1.equals(s2);
        }
        String s = s1 + s1;
        String left = s.substring(2, n + 2);
        String right = s.substring(n - 2, 2 * n - 2);
        return s2.equals(left) || s2.equals(right);
    }
}
