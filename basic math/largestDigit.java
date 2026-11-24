//You are given an integer n. Return the largest digit present in the number.

public class largestDigit {
    public static int larDigit(int n){
        int maxDigit = 0;
        while(n>0){
            int digit = n%10;
            if(maxDigit<digit)
                maxDigit= digit;
            n = n/10;
        }
        return maxDigit;
    }
    public static void main(String[] args) {
        int n = 58321;
        int result = larDigit(n);
        System.out.println(result);
    }
    
}
