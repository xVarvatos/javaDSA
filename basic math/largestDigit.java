//You are given an integer n. Return the largest digit present in the number.

public class largestDigit {
    public static int larDigit(int n){
        // let n = 123 we shall return 3 cause its largest amoung them
        int maxDigit = 0;
        while(n>0){
            maxDigit = n%10;
            System.out.println(maxDigit);
            int digit = n/10;
            if(digit == maxDigit){
            }else{
                maxDigit = digit;
            }
    }
    return maxDigit;
       
    }
    public static void main(String[] args) {
        int n = 7658;
        int result = larDigit(n);
        System.out.println(result);
        
    }
    
}
