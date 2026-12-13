// Given an array of integers called nums, sort the array in non-decreasing order using the insertion sort 
// algorithm and return the sorted array.
// A sorted array in non-decreasing order is an array where each element is greater than or equal to 
// all preceding elements in the array.
package sorting;

import java.util.Arrays;

public class insertionSort {
    public static int[] insertionSort(int[] nums){
        for(int i = 1;i<nums.length;i++){
            int key = nums[i];
            int j = i-1;
            while(j>=0 && key < nums[j]){
                nums[j+1]=nums[j];
                j--;
            }
        nums[j+1]= key;    
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] arr = {1,5,4,2,7,9};
        int[] result = insertionSort(arr);
        System.out.println(Arrays.toString(result));
        
    }
    
}
