package Arrays;

public class findMaxConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] nums){
        int maxCount = 0;
        int count = 0;
        for(int i = 0; i < nums.length;i++){
            if(nums[i] == 1){
                count++;
                if(count>maxCount){
                    maxCount= count;
                }
            }else if(nums[i] == 0){
                count = 0;
            }
        }
        return maxCount;
    }
    public static void main(String[] args) {
        int[] arr = {1,1,0,1,1,1,0,1};
        int result = findMaxConsecutiveOnes(arr);
        System.out.println(result);
    }
    
}
