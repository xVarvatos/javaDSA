package Arrays;

public class secondLargest {
    public static int secondLargest(int[] nums){
        int max = nums[0];
        int secondMax = Integer.MIN_VALUE;
        for(int i = 1; i <nums.length; i++){
            if(nums[i]>max){
                int temp = max;
                max = nums[i];
                secondMax = temp;
            }else if(nums[i] != max && nums[i]> secondMax){
                secondMax = nums[i];
            }
            
        }
        if(secondMax == Integer.MIN_VALUE) return -1;
        return secondMax;
    }
    public static void main(String[] args) {
        int[] arr = {5,5,5,5};
        int result = secondLargest(arr);
        System.out.println(result);
        
    }
    
}
