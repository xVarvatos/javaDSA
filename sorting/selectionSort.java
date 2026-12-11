// Given an array of integers nums, sort the array in non-decreasing order using the selection sort algorithm and
//  return the sorted array.
// A sorted array in non-decreasing order is an array where each element is greater than or equal to all previous elements 
// in the array.
package sorting;

import java.util.Arrays;

public class selectionSort {
    public static int[] selectionSort(int[] nums){
        for(int i = 0; i<nums.length;i++){
            int minIndex = i;
            for(int j = i+1; j<nums.length; j++){
                if(nums[j]<nums[minIndex]){
                    minIndex = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] arr = {3,6,1,4,8,2,9,5};
        int[] result = selectionSort(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
