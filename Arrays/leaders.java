package Arrays;

import java.util.ArrayList;

public class leaders {
    public static ArrayList<Integer> leaders(int[] nums){
        ArrayList<Integer> List = new ArrayList<>();
        int maxRight = nums[nums.length - 1];
        List.add(maxRight);
        for(int i = nums.length-2; i>= 0; i--){
            if(nums[i] > maxRight){
                List.add(nums[i]);
                maxRight = nums[i];
            }
        }
        int low = 0;
        int high = List.size()-1;
        while(low<high){
            int temp = List.get(low);
            List.set(low, List.get(high));
            List.set(high, temp);
            low++;
            high--;
        }
        return List;
    }
    public static void main(String[] args) {
        int[] nums = {10, 22, 12, 3, 0, 6};
        ArrayList result = leaders(nums);
        System.out.println(result);

    }
    
}
