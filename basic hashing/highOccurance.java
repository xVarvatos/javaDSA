// Given an array nums of n integers, find the most frequent element in it i.e., the element that occurs the maximum number of times. If there are multiple elements that appear a maximum number of times, find the smallest of them.
import java.util.Arrays;
public class highOccurance {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,3,3};
        int max =arr[0];
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        int[] freq = new int[max+1];
        for(int i =0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        System.out.println(Arrays.toString(freq));
        
        int maxFreq = 0;
        int answer = 0;
        for(int i = 0; i<freq.length;i++){
            if(freq[i]>maxFreq){
                maxFreq = freq[i];
                answer = i;
            }
        }
        System.out.println(answer);

    }
    
}
