// Given an array arr of n elements. The task is to reverse the given array. The reversal of array should be inplace.

import java.util.Arrays;

public class array4 {
    public static void reverse(int[] arr, int n){
        int i =0;
        int j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }

    }
    public static void main(String[] args) {
        int n = 5;
        int[] arr = {1,3,5,7,9};
        reverse(arr, n);
        System.out.println(Arrays.toString(arr));

        
    }
    
}
