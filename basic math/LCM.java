// You are given two integers n1 and n2. You need find the Lowest Common Multiple (LCM) of the two given numbers. Return the LCM of the two numbers.

// The Lowest Common Multiple (LCM) of two integers is the lowest positive integer that is divisible by both the integers.
public class LCM {
    public static int LCM(int n1, int n2){
        int LCM = (n1 / EuAlGCD(n1, n2)) * n2;
        return LCM;
        
    }  
    public static int EuAlGCD(int n1, int n2){
        while(n2 != 0){
            int rem = n1%n2;
            n1 = n2;
            n2 = rem;
        }
        return n1;
    }
    public static void main(String[] args) {
        int result = LCM(12, 18);
        System.out.println(result);        
    }
    
}
