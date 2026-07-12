public class xpowern {
    public static int optimizedpower(int a , int n){
        if (n==0){
            return 1;
        }
        int power = optimizedpower(a, n/2);
        int square= power*power;
        if (n%2!=0){
            return a*square ;
        }
        return square;
    }
    public static void main(String[] args) {
        int a =2;
        int n=3;
        System.out.println(optimizedpower(a, n));   
    } 
}
