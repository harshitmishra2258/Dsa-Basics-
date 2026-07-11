public class Factorial{
    public static int Factorial(int Factor){
        int n=1;
        for (int i=1;i<=Factor;i++) {
            n=n*i;
        }
        return n;
    }
    public static void main(String[] args) {
        System.out.println(Factorial(4));
    }
}