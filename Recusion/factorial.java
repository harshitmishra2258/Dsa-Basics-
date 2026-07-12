public class factorial {
    public static  int factor(int n) {
        if (n==1){
            return 1;
        }
        int fnm1=factor(n-1);
        int fn= n*fnm1;
        return fn; 
    }
    public static void main(String[] args) {
        int n = 4;
        System.out.println(factor(n));

        
    }
    
}
