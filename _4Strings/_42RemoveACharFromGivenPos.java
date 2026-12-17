public class _42RemoveACharFromGivenPos {
    public static void main(String[] args) {
        String s = "abcde";
        int pos=1;
        System.out.println(removeCharacter(s, pos));
    }
    public static String removeCharacter(String s, int pos) {
        String res="";
        
        for(int i=0; i<s.length(); i++){
            if(i != pos){
                res = s.substring(0, pos) + s.substring(pos + 1);
                break;
            }
        }
        return res;
    }
}
