public class _4CheckIdenticalMatrices {
    public static void main(String[] args) {
        int a[][] = {
                { 1, 2 },
                { 3, 4 }
        };
        int b[][] = {
                { 1, 2 },
                { 3, 4 }
        };
        System.out.print(identicalMat(a, b));
    }

    public static boolean identicalMat(int[][] mat1, int[][] mat2) {
        int n=mat1.length;
        
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(mat1[i][j] != mat2[i][j]){
                    return false;
                }
            }
        }
        return true;
    }
}
