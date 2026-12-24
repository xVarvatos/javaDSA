package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class spiralMatrix {
    public static ArrayList<Integer> spiralMatrix(int[][] matrix){
        int top =0;
        int bottom = matrix.length-1;
        int left =0;
        int right = matrix[0].length-1;
        ArrayList<Integer> List = new ArrayList<>();

        while(top<= bottom && left <= right){
            for(int i = left; i<=right ; i++){
                List.add(matrix[top][i]);
            } 
            top++;
            for(int i = top; i<=bottom;i++){
                List.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int i = right; i>=left ; i--){
                List.add(matrix[bottom][i]);
            }
            bottom--;
            }
            
            
            if(left <= right){
                for(int i = bottom; i>=top;i--){
                List.add(matrix[i][left]);
            }
            left++;
            }
            
            
        }
        return List;

    }
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4 ,5 ,6}, {7, 8, 9}};
        ArrayList result = spiralMatrix(arr);
        System.out.println(result);
    }
    
}
