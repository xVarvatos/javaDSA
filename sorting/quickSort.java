package sorting;

import java.util.Arrays;

public class quickSort {
    public static int partion(int[] nums, int low, int high){
        int pivot= nums[low];
        int i =low;
        int j = high;
        while(i<j){
            while(nums[i]<= pivot && i<= high-1){
                i++;
        }
        while(nums[j]>pivot && j>= low+1){
            j--;
        }
        if(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        
        }
        int temp = nums[low];
        nums[low] = nums[j];
        nums[j] = temp;
        return j;
    }
    public static int[] quickSort(int[] nums, int low, int high){
        if(low<high){
            int partion = partion(nums,low,high);
            quickSort(nums, low, partion-1);
            quickSort(nums, partion+1, high);
        }
        return nums;
    }
    public static int[] quick(int[] nums){
        return quickSort(nums, 0, nums.length-1);
    }
    public static void main(String[] args) {
        int[] arr = {4,6,2,5,7,9,1,3};
        int[] result = quick(arr);
        System.out.println(Arrays.toString(result));
    }
    
}

