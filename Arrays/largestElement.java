package Arrays;

public class largestElement {
    public static int largestElement(int[] nums){
        int max = 0;
        for(int i = 0 ; i<nums.length; i++){
            if(nums[i]>max){
                max = nums[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,56,43,23,456,789,22,12};
        int result = largestElement(arr);
        System.out.println(result);
        
    }
    
}
