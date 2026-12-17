public class _40ToggleCase {
    public static void main(String[] args) {
        String s = "geeksForgEeks";
        System.out.println(toggleCase(s));
    }

    public static String toggleCase(String s) {
        String res = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLowerCase(ch)) {
                res += Character.toUpperCase(ch);
            } else if (Character.isUpperCase(ch)) {
                res += Character.toLowerCase(ch);
            } else {
                res += ch;
            }
        }

        return res;

    }
}
