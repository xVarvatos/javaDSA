// You are given two integers n1 and n2. You need find the Greatest Common Divisor (GCD) of the two given numbers. Return the GCD of the two numbers.

// The Greatest Common Divisor (GCD) of two integers is the largest positive integer that divides both of the integers

public class GCD {
    public static int GCD(int n1, int n2){
        int n = Math.min(n1, n2);
        for(int i = n; i >=1; i--){
            if(n1%i==0 && n2%i==0)
                return i;
            }
        return 0;
        }

    //Eucledian Algorithm 
    public static int EuAlGCD(int n1, int n2){
        while(n2 != 0){
            int rem = n1%n2;
            n1 = n2;
            n2 = rem;
        }
        return n1;
    }
    public static void main(String[] args) {
        int result = GCD(48, 18);
        System.out.println(result);
        int result2 = EuAlGCD(48, 18);
        System.err.println(result2);
        
    }
    
}
