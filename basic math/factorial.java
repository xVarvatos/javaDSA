// You are given an integer n. Return the value of n! or n factorial.

// Factorial of a number is the product of all positive integers less than or equal to that number.

public class factorial {
    public static int factorial(int n){
        if(n == 0){
            return 1;
        }else{
            return n * factorial(n-1);
        }
        
    }
    public static void main(String[] args) {
        int n = 123;
        int result = factorial(n);
        System.out.println(result);
        
    }
    
}
