package sorting;

import java.util.Arrays;

public class bubbleSort{
    public static int[] bubbleSort(int[] nums){
        for(int i = 0; i<nums.length ; i++){
            for(int j = 0; j< nums.length -i -1; j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] arr = {1,4,5,2,7,3,9,4,11,6};
        int[] result = bubbleSort(arr);
        System.out.println(Arrays.toString(result));
    }
}