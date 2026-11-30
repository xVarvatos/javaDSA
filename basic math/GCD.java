public class GCD {
    public static int GCD(int n1, int n2){
        int n = Math.min(n1, n2);
        for(int i = n; i >=1; i--){
            if(n1%i==0 && n2%i==0)
                return i;
            }
        return 0;
        }
    public static void main(String[] args) {
        int result = GCD(9, 8);
        System.out.println(result);
        
    }
    
}
