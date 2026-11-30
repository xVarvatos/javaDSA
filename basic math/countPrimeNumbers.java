// You are given an integer n. You need to find out the number of prime numbers in the range [1, n] (inclusive). Return the number of prime numbers in the range.

// A prime number is a number which has no divisors except, 1 and itself.

public class countPrimeNumbers {
    public static int primeUptoN(int n){
        if(n==0 || n==1)
            return 0;
        int count = 0;
        for(int i = 2;i<=n;i++){
            if(isPrime(i)){
            count++;
            }
        }
        
        return count;
        
    }
    public static boolean isPrime(int n){
        if(n<=1)
            return false;
        for(int i = 2; i<n ; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int n = 11;
        int result = primeUptoN(n);
        System.out.println(result);
        
    }
    
}
