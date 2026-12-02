// Given an integer N, return the sum of first N natural numbers. Try to solve this using recursion.
package recursion;
public class sumOfN {
    public static int sumNumbers(int n){
        if(n == 0){
            return 0;
        }else{
            return n + sumNumbers(n-1);
        }
    }
    public static void main(String[] args) {
        int result = sumNumbers(5);
        System.out.println(result);
        
    }
}
