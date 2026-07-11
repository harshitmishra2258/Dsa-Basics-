public class Perfecttriangle {
    public static void PerfectTriangle(int lines) {
        for (int i = 1; i <= lines; i++) {
            for (int j=1;j<=lines-i;j++){
                System.out.print(" ");
            }
            for (int j = 1; j <=2*i-1; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
        
    }
    public static void main(String args[]){
        PerfectTriangle(4);
    }
    
}
