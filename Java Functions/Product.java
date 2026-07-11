import java.util.*;

public class Product {
    public static int multiply(int a,int b){
    // Scanner sc = new Scanner(System.in);
    // a=sc.nextInt();
    // b=sc.nextInt();
    int product= a*b;
    // System.out.println(product);
    return product;
}
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        // Scanner sc = new Scanner(System.in);
        int prod=multiply(a,b);
        System.out.println(prod);
    }
    
}
