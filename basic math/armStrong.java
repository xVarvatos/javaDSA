// You are given an integer n. You need to check whether it is an armstrong number or not. Return true if it is an armstrong number, otherwise return false.

// An armstrong number is a number which is equal to the sum of the digits of the number, raised to the power of the number of digits.

public class armStrong {
    public static int countDigit(int n){
        int count = 0;
        while(n>0){
            n = n/10;
            count++;
        }
        return count;
    }
    public static int extractDigit(int n){
        int res1 = countDigit(n);
        int num2 = 0;
        while(n>0){
            int num1 = n%10;
            int power = 1;
            for(int i = 0; i<res1; i++){
                power = num1*power;
            }
            num2 += power;
            n = n/10;
        }
        return num2;
    }

    public static boolean isArmStrong(int n){
        int res1 = extractDigit(n);
        return res1==n;
            
    }
    public static void main(String[] args) {
        int n = 15;
        boolean result = isArmStrong(n);
        System.out.println(result);
        
    }
    
}
