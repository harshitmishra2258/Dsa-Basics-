

public class Optimizedprime {
    public static boolean  Optimizedprime(int n){
        if (n==2){
            return true;
        }
        for (int i = 2; i <=Math.sqrt(n); i++) {
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static  void RangePrime(int j){
        for (int i =2; i <= j; i++) {
            if(Optimizedprime(i)){
                System.out.print(i+" ");

            }
        }
        System.out.println();

    }
    public static void main(String[] args) {
        // System.out.println(Optimizedprime(2));
        RangePrime(10);
    }
    
}
