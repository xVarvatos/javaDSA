package Arrays;

import java.util.Arrays;

public class rearrangeArray {
    public static int[] rearrangeArray(int[] nums){
        int[] result = new int[nums.length];
        int posIndex = 0;
        int negIndex = 1;

        for(int i = 0; i<nums.length;i++){
            if(nums[i]>0){
                result[posIndex] = nums[i];
                posIndex= posIndex+2;
            }else{
                result[negIndex] = nums[i];
                negIndex = negIndex+2;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {3, 1, -2, -5, 7, -4};
        int[] result = rearrangeArray(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
