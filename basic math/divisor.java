// You are given an integer n. You need to find all the divisors of n. Return all the divisors of n as an array or list in a sorted order.

// A number which completely divides another number is called it's divisor.
import java.util.ArrayList;
import java.util.Collections;

public class divisor {
    public static ArrayList<Integer> divisor(int n){
        ArrayList<Integer> divisors = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            if(n % i == 0){
                divisors.add(i);
            }
        }
        return divisors;   
    }
    public static void main(String[] args) {
        ArrayList<Integer> result = divisor(6);
        System.out.println(result);

        
    }
    
}
