public class Bimtodec {
    public static void Bintodec(int n ){
        int myNum=n;
        int pow=0;
        int decimal=0;
        while(n>0){
            int lastD=n%2;
            decimal=decimal+(lastD*(int)Math.pow(2,pow));

            pow++;
            n=n/10;

        }
        System.out.println("binary of "+myNum+" is  "+decimal);        
    }
    public static void main(String[] args) {
        Bintodec(111);
        
    }
    
}
