package Arrays;

import java.util.ArrayList;

public class pascalsTriangleComplete {
    public static ArrayList<ArrayList<Integer>> pascalsTriangleComplete(int n){
        ArrayList<ArrayList<Integer>> triangle = new ArrayList<>();
        ArrayList<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);
        triangle.add(firstRow);

        for(int i =1; i<n ; i++){
            ArrayList<Integer> previousRow = triangle.get(i-1);
            ArrayList<Integer> newRow = new ArrayList<>();
            newRow.add(1);
            for(int j = 0; j<previousRow.size()-1;j++){
                int sum = previousRow.get(j)+ previousRow.get(j+1);
                newRow.add(sum);
            }
            newRow.add(1);
            triangle.add(newRow);
            System.out.println();
        }
        return triangle;
        
    }
    public static void main(String[] args) {
        System.out.println(pascalsTriangleComplete(5));
    }
    
}
