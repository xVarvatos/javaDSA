// Given an integer n, return the factorial of n.

// Factorial of a non-negative integer, is the multiplication of all integers smaller than or equal to n (use 64-bits to return answer).
package recursion;

public class factorial {
    public static int factorial(int n){
        if(n == 0){
            return 1;
        }else if(n == 1){
            return 1;
        }else{
                return n * factorial(n-1);
        }
    }
    public static void main(String[] args) {
        int result = factorial(8);
        System.out.println(result);
    }
    
}
