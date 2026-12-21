package Arrays;
import java.util.Arrays;

public class insertionArray {
    public static int[] intersection(int[] nums1, int[] nums2) {

    int i = 0;
    int j = 0;
    int k = 0;

    int[] result = new int[Math.min(nums1.length, nums2.length)];

    while (i < nums1.length && j < nums2.length) {

        if (nums1[i] == nums2[j]) {
            result[k] = nums1[i];
            i++;
            j++;
            k++;
        }
        else if (nums1[i] < nums2[j]) {
            i++;
        }
        else {
            j++;
        }
    }

    return Arrays.copyOf(result, k);
}
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] arr2 = {3,4,5,6};
        int[] result = intersection(arr, arr2);
        System.out.println(Arrays.toString(result));
    }
}
