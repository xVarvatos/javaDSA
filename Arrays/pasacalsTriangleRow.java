package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class pasacalsTriangleRow {
    public static ArrayList<Integer> pascalsRow(int r){
        ArrayList<Integer> result = new ArrayList<>();
        int ans = 1;
        result.add(ans);
        for(int i =1;i<r;i++){
            ans = ans* (r-i)/i;
            result.add(ans);
        }
        return result;
    }
    public static void main(String[] args) {
        ArrayList answer = pascalsRow(5);
        System.out.println(answer);

    }
    
}
