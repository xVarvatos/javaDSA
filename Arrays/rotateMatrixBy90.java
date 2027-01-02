package Arrays;

public class rotateMatrixBy90 {
    //burte force
    public static void MatrixRotate90(int[][] matrix){
        int n = matrix.length;
        int[][] ans= new int[n][n];
        for(int i = 0; i<n;i++){
            for(int j = 0; j<n; j++){
                ans[j][n-1-i] = matrix[i][j];
            }
        }
        for(int i =0;i<n;i++){
            for(int j =0; j<n;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void matrixRotate90Optimized(int[][] matrix){
        int n = matrix.length;
        for(int i = 0; i<n; i++){
            for(int j = i+1;j<n;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        reverseRow(matrix, n);
        for(int i =0;i<n;i++){
            for(int j =0; j<n;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void reverseRow(int[][] matrix, int n){
        for(int i =0; i<n;i++){
            int left = 0;
            int right = n-1;
            while(left<right){
                int temp = matrix[i][left];
                matrix[i][left]= matrix [i][right];
                matrix[i][right] = temp;
                left++;
                right--;    
            }
        }
    }
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3}, 
            {4, 5, 6}, 
            {7, 8, 9}
        };
        matrixRotate90Optimized(matrix);
    }
    
}
