package recursion;
import java.util.Arrays;

public class reverseArray {
    public static int[] reverseArray(int [] nums){
        int left = 0;
        int right = nums.length -1 ;
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
        return nums;

    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int [] result = reverseArray(arr);
        System.out.println(Arrays.toString(result));        
    }
    
}
