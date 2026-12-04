package recursion;

public class isArraySorted {
    public static boolean isSorted(int[] nums){
        for(int i = 0; i< nums.length -1; i++){
            if(nums[i]>nums[i+1])
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {1,5,5,7,9};
        boolean result = isSorted(arr);
        System.out.println(result);
        
    }
    
}
