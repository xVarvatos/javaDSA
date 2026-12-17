package Arrays;
import java.util.Arrays;

public class rotateArrayByOne {
    public static void rotateArrayByOne(int[] nums){
        if(nums.length == 0) System.out.println(0);
        int first = nums[0];
        for(int i = 1; i < nums.length; i++){
            nums[i-1] = nums[i];
        }
        nums[nums.length-1]= first;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        rotateArrayByOne(arr);
        System.out.println(Arrays.toString(arr));
    }
    
}
