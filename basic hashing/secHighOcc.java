// Given an array of n integers, find the second most frequent element in it.
// If there are multiple elements that appear second most frequent times, find the smallest of them.
// If second most frequent element does not exist return -1.
import java.util.Arrays;
public class secHighOcc {
    public static int secondMostOccuringElement(int[] arr){
        int max = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int[] freq = new int[max+1];    
        for(int i = 0; i<arr.length;i++){
            freq[arr[i]]++;
        }
        System.out.println(Arrays.toString(freq));

        int maxFreq = 0;
        int secondMaxFreq = 0;
        int maxElement = -1;
        int answer = -1;
        for(int i = 0; i<freq.length;i++){
            if(freq[i]>maxFreq){
                int temp = maxFreq;
                maxFreq = freq[i];
                secondMaxFreq = temp;
                answer = maxElement;
                maxElement = i;
                
            }else if(freq[i] < maxFreq && freq[i] > secondMaxFreq){
                secondMaxFreq = freq[i];
                answer = i;
            }
        }
        if(secondMaxFreq==0)
            answer = -1;
        return answer;


    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,2,3,2,3};
        int result = secondMostOccuringElement(arr);
        System.out.println(result);
        
    }
}
