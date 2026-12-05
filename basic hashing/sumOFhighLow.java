// Given an array of n integers, find the sum of the frequencies of the highest occurring number and lowest occurring number.

import java.util.Arrays;

public class sumOFhighLow {
    public static  int sumHighestAndLowestFrequency(int[] nums) {
        int max = 0;
        for(int i = 0; i<nums.length;i++){
            if(nums[i]>max){
                max= nums[i];
            }
        }
        int[] freq = new int[max+1];
        for(int i = 0; i<nums.length;i++){
            freq[nums[i]]++;
        }
        System.out.println(Arrays.toString(freq));

        int maxFreq = 0;
        int lowFreq= Integer.MAX_VALUE;
        for(int i =0; i<freq.length;i++){
            if(freq[i]>maxFreq){
                maxFreq = freq[i];
            }
        }
        for(int i = 0; i<freq.length;i++){
            if(freq[i]> 0 && freq[i]<lowFreq){
                lowFreq = freq[i];
            }
        }

        return maxFreq+lowFreq;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,2,3,2,3,4};
        int result = sumHighestAndLowestFrequency(arr);
        System.out.println(result);
        
    }
    
}
