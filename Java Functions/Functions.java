import java.util.*;
public class Functions{
    public static void primeSum(int num1,int num2){
        
        int sum = num1+num2;
        System.out.println(sum);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);

        int num1 =sc.nextInt();
        int num2 = sc.nextInt();
        primeSum(num1,num2);


    }
}