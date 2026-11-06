public class array3 {
    static boolean arraySortedOrNot(int[] arr, int n){
        for (int i = 0; i < n-1; i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
            
        }
        return true;
    }
    public static void main(String[] args) {
        int n=5;
        int[] arr = {1,2,3,4,5};
        boolean result = arraySortedOrNot(arr,n);
        System.out.println(result);


        

    }
}
