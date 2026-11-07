// You are given an integer n. You need to return the number of digits in the number.

// The number will have no leading zeroes, except when the number is 0 itself.

public class problem1 {
    public static int countDigit(int n){
        int count=0;
        if(n==0){
            return 1;
        }else{
            
            while(n>0){
                n = n/10;
                count++;
            }

        }
        return count;
    }
    public static void main(String[] args) {
        int n = 4234;
        int result = countDigit(n);
        System.out.println(result);
        
    }
    
}
