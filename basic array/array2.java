// Count of odd numbers in Array
// Given an array of n elements. The task is to return the count of the number of odd numbers in the array

public class array2 {
    public static int countOdd(int[] arr,int n){
        int count=0;

        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx]%2!=0){
                count++;

            }
        }

        return count;
    }
    public static void main(String[] args) {
        int n=5;
        int[] arr={1,2,3,4,5};
        
        int result = countOdd(arr,n);
        System.out.println(result);
    }
    
}
