package Arrays;

import java.util.Arrays;

public class unionArray {
    public static int[] unionArray(int[] nums1, int[] nums2){
        int maxlength = nums1.length+nums2.length;
        // if(maxlength<nums2.length) maxlength=nums1.length;
        int i = 0;
        int j = 0;
        int k =0;
        int[] temp= new int[maxlength];
        while(i<nums1.length && j<nums2.length){
            int value;
            if(nums1[i] < nums2[j]){
                value = nums1[i];
                i++;
            }else if(nums1[i] > nums2[j]){
                value = nums2[j];
                j++;
            }else{
                value = nums1[i];
                i++;
                j++;
            }
            if(k == 0 || temp[k-1] != value){
                temp[k] = value;
                k++;
            }
        }
        while(i<nums1.length){
            int value = nums1[i];
            if(k == 0 || temp[k-1] != value){
                temp[k] = value;
                i++;
                k++;
            }
        }
        while (j <nums2.length) {
            int value = nums2[j];
            if(k == 0 || temp[k-1] != value){
                temp[k] = value;
                j++;
                k++;
            }
            
        }
        return Arrays.copyOf(temp, k);
    }
    public static void main(String[] args) {
        int[] arr1 = {1,2,3};
        int[] arr2 = {3,4,5};
        int[] result = unionArray(arr1, arr2);
        System.out.println(Arrays.toString(result));
    }
    
}
