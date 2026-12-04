// Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
package recursion;

public class sumOfDigits {
    public static int addDigits(int n){
        while(n>9){
            int sum = 0;
            int temp = n;
            while(temp>0){
                int digit = temp%10;
                sum += digit;
                temp = temp/10;
            }
            n = sum;

            
        }
        return n;
    }
    public static void main(String[] args) {
        int result = addDigits(9875);
        System.out.println(result);
    }
    
}
