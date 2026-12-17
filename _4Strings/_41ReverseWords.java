public class _41ReverseWords {
    public static void main(String[] args) {
        String s = "i.like.this.program.very.much";
        System.out.println(reverseWords(s));
    }

    public static String reverseWords(String s) {
        String word = "";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch != '.') {
                word += ch;
            } else {
                if (!word.isEmpty()) {
                    if (result.isEmpty()) {
                        result = word;
                    } else {
                        result = word + "." + result;
                    }
                    word = "";
                }
            }
        }

        if (!word.isEmpty()) {
            if (result.isEmpty()) {
                result = word;
            } else {
                result = word + "." + result;
            }
        }

        return result;
    }
}
