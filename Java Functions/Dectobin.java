public class Dectobin {
    public static void Dectobin(int dec){
        int b=dec;
        int bin=0;
        int pow=0;
        int rem=0;
        while(dec>0){
            rem=dec%2;
            bin=bin +(rem*(int)Math.pow(10,pow));
            pow++;
            dec=dec/2;
        }
        System.out.println("Binary of "+b+" is "+ bin);

    }
    public static void main(String[] args) {
        Dectobin(7);
    }
    
}
