package Arrays;

import java.util.Arrays;

public class rotateArray {
    public static void rotateArrayByOne(int[] nums){
        if(nums.length == 0) return;
        int first = nums[0];
        for(int i = 1; i < nums.length; i++){
            nums[i-1] = nums[i];
        }
        nums[nums.length-1]= first;
    }
    public static void rotateArray(int[] nums, int k) {
        int n = nums.length;
        if(k>=n) k = k%n;
        for(int i = 0; i<k; i++){
            rotateArrayByOne(nums);
        } 
    }
    public static void main(String[] args) {
        int[] arr = {3,4,1,5,3,-5};
        rotateArray(arr, 8);
        System.out.println(Arrays.toString(arr));
    }
    
}
