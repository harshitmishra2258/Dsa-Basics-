public class Hollowrhombus {
    public static void Hollowrhombus(int lines) {
        for (int i = 1; i <= lines; i++) {
            for (int j = 1; j <= lines-i; j++) {
                System.out.print(" ");
                
            }
            for (int j=1;j<=lines;j++){
                if(i==1||i==lines||j==1||j==lines){
                    System.out.print("*");

                }
                else{
                    System.out.print(" ");

                }

            }
            System.out.println();
            
        }
        
    }
    public static void main(String args[]){
        Hollowrhombus(5);
    }
    
}
