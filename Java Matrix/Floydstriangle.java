public class Floydstriangle {
    public static void Floydstriangle(int lines) {
        int counter=1;
        for (int i = 1; i <=lines; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter+" ");
                counter++;
                
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Floydstriangle(6);
    }
    
}
