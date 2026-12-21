// Given a string s which may contain lowercase and uppercase characters. The task is to remove all duplicate characters from the string and find the resultant string. The order of remaining characters in the output should be same as in the original string.

// Input: s = "geEksforGEeks"
// Output: "geEksforG"

import java.util.HashSet;

public class _44StringDuplicatesRemoval {
    public static void main(String[] args) {
        String s = "geEksforGEeks";
        System.out.println(removeDuplicates(s));
    }

    static String removeDuplicates(String s) {
        HashSet<Character> set=new HashSet<>();
        String res="";
        
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            
            if(!set.contains(ch)){
                set.add(ch);
                res=res+ch;
            }
        }
        return res;
    }
}
