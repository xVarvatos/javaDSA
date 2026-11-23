//Question:You are given an integer n. Return the integer formed by placing the digits of n in reverse order.

public class problem3{
    public static int reverseNumber(int n) {
        if(n==0)
            return 0;
        else{
            int reverse =0;
            while(n>0){
                int digit = n%10;
                reverse = reverse * 10 +digit;
                n = n/10;
            }
        return reverse;

        }
            
        }

    public static void main(String[] args) {
        int n = 1234;
        int result = reverseNumber(n);
        System.out.println(result);
        
    }
}

