// Given an integer array nums of size n, return the majority element of the array.

// The majority element of an array is an element that appears more than n/2 times in the array. 
// The array is guaranteed to have a majority element.
package Arrays;

public class majorityElement {
    //brute force approach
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
    // hashing 
    public static int majorityElementHashing(int[] nums){
        int max = 0;
        for(int i =0; i<nums.length;i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }
        int[] freq = new int[max+1];
        for(int i =0; i<nums.length;i++){
            freq[nums[i]]++;
        }
        int maxfreq=0;
        int answer =0;

        for(int i =0; i<freq.length;i++){
            if(freq[i]> maxfreq){
                maxfreq = freq[i];
                answer = i;
            }
        }
        if(maxfreq>(nums.length/2))
            return answer;
        return -1;

    }
    public static void main(String[] args) {
        int[] arr = {7,0,0,1,7,7,2,7,7};
        int result = majorityElement(arr);
        System.out.println(result);
        int[] arr2 = {1,1,1,2,1,2};
        int result2 = majorityElementHashing(arr2);
        System.out.println(result2);

    }
    
}
