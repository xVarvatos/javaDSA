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
