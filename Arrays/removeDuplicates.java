package Arrays;

public class removeDuplicates {
    public static int removeDuplicate(int[] nums){
        if(nums.length == 0) return 0;
        int i=0;
            for(int j =1; j<nums.length;j++){
                if(nums[j] != nums[i]){
                    nums[i+1]=nums[j];
                    i++;
                }
            }
            return i+1;

        }
        public static void main(String[] args) {
            int[] arr = {};
            int result = removeDuplicate(arr);
            System.out.println(result);
        }
    }
    

