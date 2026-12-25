package Arrays;

public class pascalsTriangle {
    public static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }else{
            return n*factorial(n-1);
        }
    }
    public static int pascalsTriangle(int r, int c){
        int element = factorial(r-1)/(factorial(c-1)*factorial(r-c));
        return element;
    }
    public static int pascalsTriangleOptimized(int r, int c){
        int n = r-1;
        int k = Math.min(c - 1, r - c);
        int result = 1;
        for(int i =0; i<k;i++){
            result = result * (n-i)/(i+1);
        }
        return result;
    }
    public static void main(String[] args) {
        int result = pascalsTriangle(5, 3);
        System.out.println(result);
        int result2 = pascalsTriangleOptimized(6, 4);
        System.out.println(result2);
    }    
}
