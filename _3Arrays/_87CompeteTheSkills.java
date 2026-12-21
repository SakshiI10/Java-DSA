// Given an array arr[]. Your task is to return an integer denoting the total number of times digit k appears in the array.

// Input: k = 1, arr[] = [11, 12, 13, 14, 15]
// Output: 6 

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _87CompeteTheSkills{
    public static void main(String[] args) {
        Integer[] a = {4, 2, 7};
        Integer[] b = {5, 6, 3};

        List<Integer> listA = Arrays.asList(a);
        List<Integer> listB = Arrays.asList(b);

        System.out.println(scores(listA, listB));
    }

    public static List<Integer> scores(List<Integer> a, List<Integer> b) {
        List<Integer> res=new ArrayList<>();
        int scoreA=0;
        int scoreB=0;
        
        for(int i=0; i<a.size(); i++){
            if(a.get(i)>b.get(i)){
                scoreA++;    
            } else if(a.get(i)<b.get(i)){
                scoreB++;
            } 
        }
        res.add(scoreA);
        res.add(scoreB);
        return res;
    }
}