package Arrays;

public class missingNumber {
    public static int missingNumber(int[] nums){
        //Sum method
        int expectedSum =0;
        int actualSum = 0;
        for(int i = 0; i<=nums.length;i++){
            expectedSum += i;
        }
        for(int i =0;i<nums.length;i++){
            actualSum += nums[i];
        }
        return expectedSum-actualSum;
    }
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,5,6};
        int result = missingNumber(arr);
        System.out.println(result);
    }
    
}
