// Given an array of integers, nums,sort the array in non-decreasing order using the merge sort algorithm. 
// Return the sorted array.
// A sorted array in non-decreasing order is one in which each element is either greater than or 
// equal to all the elements to its left in the array.
package sorting;

import java.util.Arrays;

class mergeSort{
    public static int[] mergeSort(int[] nums, int low, int high){
        if(low>= high) return nums;
        int mid = low+(high-low)/2;
        mergeSort(nums, low, mid);
        mergeSort(nums, mid+1, high);
        merge(nums, low, mid, high);
        return nums;
    }
    public static void merge(int[] nums, int low,int mid,int high){
        int i = low;
        int j = mid+1;
        int k = 0;
        int[] temp = new int[high - low + 1];
        while(i<= mid && j<= high){
            if(nums[i]<nums[j]){
                temp[k] = nums[i];
                i++;
            }else{
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k]= nums[i];
            i++;
            k++;
        }
        while(j<= high){
            temp[k] = nums[j];
            j++;
            k++;
        }
        for(int x = 0; x<temp.length;x++){
            nums[low+x] = temp[x];

        }
    }
    public static int[] merge(int[] nums){
        return mergeSort(nums, 0, nums.length-1);
    }
    public static void main(String[] args) {
        int[] arr = {1,4,2,6,7,3,9,5};
        int[] result = merge(arr);
        System.out.println(Arrays.toString(result));

    }
}