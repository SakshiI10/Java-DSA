// Given an array arr[] of integers, find the minimum number of operations required to make all its elements 0.
// In one operation,
// Choose a contiguous subarray containing only non-zero elements and replace all its elements with 0.
// The operation can be performed only if the array contains at least one 0.

// Input: arr[] = [3, 0, 4, 5] 
// Output: 2

public class _85MakeArr0WithSubArr {
    public static void main (String[] args){
        int[] arr = {3, 0, 4, 5};
        System.out.println(arrayOperations(arr));
    }

    static int arrayOperations(int[] arr) {
        int n=arr.length;
        boolean hasZero = false;
        
        for(int x : arr){
            if(x==0){
                hasZero=true;
                break;
            }
        }
        if(!hasZero){
            return -1;
        }
        
        int count=0;
        for(int i=0; i<n; i++){
            if(arr[i] != 0){
                count++;
                
                while(i<n && arr[i] != 0){
                    i++;
                }
            }
        }
        return count;
    }
}
