package Arrays;

import java.util.Arrays;

public class moveZeros {
    public static void moveZeroes(int[] nums){
        int i;
        int j =0;
        for(i=0;i<nums.length;i++){
            if(nums[i] != 0){
                nums[j]= nums[i];
                j++;
            }
        }
        while(j<nums.length){
            nums[j]=0;
            j++;
        }
    }
    public static void main(String[] args) {
        int[] arr = {0,1,4,0,5,2};
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
    
}
