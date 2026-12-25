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
    public static void main(String[] args) {
        int result = pascalsTriangle(5, 3);
        System.out.println(result);
    }    
}
