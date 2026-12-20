package Arrays;

public class missingNumber {
    //Sum method
    public static int missingNumber(int[] nums){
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
    public static int missingNumberSorting(int[] nums){
        //lets sort the array first
        for(int i =0; i<nums.length;i++){
            for(int j= 0; j<nums.length -i -1;j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;            
                }
            }
        }
        //now comparing indices
        for(int i =0; i<nums.length;i++){
            if(nums[i] != i)
                return i;
        }
        return nums.length;
    }
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,5,6};
        int result = missingNumberSorting(arr);
        System.out.println(result);
    }
    
}
