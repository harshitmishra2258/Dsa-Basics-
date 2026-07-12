public class sum {
    public static int totalsum(int n) {
        if (n==1){
            return 1;
        }
        int sum = n+totalsum(n-1);
        return sum;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.print(totalsum(n));

        
    }
    
}
