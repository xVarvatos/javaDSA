// Given an integer array nums of size n, return the majority element of the array.

// The majority element of an array is an element that appears more than n/2 times in the array. 
// The array is guaranteed to have a majority element.
package Arrays;

public class majorityElement {
    public static int majorityElement(int[] nums){
        for(int i =0; i<nums.length;i++){
            int element = nums[i];
            int count = 0;
            for(int j =0; j<nums.length;j++){
                if(nums[j] == element) count++;
            }
            if(count > (nums.length/2)) return element;

        }
        return -1;
    }
    
}
