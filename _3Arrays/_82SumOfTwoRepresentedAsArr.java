// Given two arrays arr1[] of size n and arr2[] of size m, where each array represents a number and each element represents a digit, find the sum of the two numbers. The resulting sum should also be returned as an array, where each element represents a digit of the sum.
// Note: There are no leading zeroes in arr1[] and arr2[].

// Input: arr1[] = [5, 6, 3], arr2[] = [8, 4, 2]
// Output: [1, 4, 0, 5]

import java.util.ArrayList;
import java.util.Collections;

public class _82SumOfTwoRepresentedAsArr {
    public static void main (String[] args){
        int[] arr1 = {5, 6, 3};
        int[] arr2 = {8, 4, 2};
        System.out.println(addArrays(arr1, arr2));
    }

    public static ArrayList<Integer> addArrays(int[] arr1, int[] arr2) {
        ArrayList<Integer> ans = new ArrayList<>();
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) {
                sum += arr1[i--];
            }

            if (j >= 0) {
                sum += arr2[j--];
            }

            ans.add(sum % 10);
            carry = sum / 10;
        }
        Collections.reverse(ans);
        return ans;
    }
}
