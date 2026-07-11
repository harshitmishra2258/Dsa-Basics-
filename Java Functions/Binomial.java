
public class Binomial {
    public static int Binomia(int n ,int r){
        int factn=Factorial(n);
        int factr=Factorial(r);
        int nmr=Factorial(n-r);
        int binomial= factn/(factr*nmr);
        return binomial;

    }
    public static int Factorial(int Factor){
        int n=1;
        for (int i=1;i<=Factor;i++) {
            n=n*i;
        }
        return n;
    }
    public static void main(String[] args) {
        System.out.println(Binomia(5, 3));
        // Scanner sc=new Scanner(System.in);
        // System.out.println(Factorial(Factor));./
    }
    
}
