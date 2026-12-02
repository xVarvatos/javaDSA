package recursion;

public class sumOfArray {
    public static int sumOfArray(int[] nums, int index){
        if(index == nums.length){
            return 0;
        }else{
            return nums[index] + sumOfArray(nums, index+1);
        }
    }
    public static int sumOfArray2(int [] nums, int index){
        if(index == -1){
            return 0;
        }else{
            return nums[index] + sumOfArray2(nums, index-1);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int result = sumOfArray(arr , 0);
        System.out.println(result);
        int result2 = sumOfArray2(arr, arr.length - 1);
        System.out.println(result2);

    }
    
}
