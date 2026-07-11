public class Star {
    public static void Star(int totRows,int Cols) {
        for (int i = 1; i <=totRows; i++) {
            for (int j = 1; j <=Cols; j++) {
                if(i==1||i==totRows||j==1||j==Cols){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");

                }

            }System.out.println("");
            
        }
        
    }
    public static void main(String[] args) {
        Star(6, 6);
    
    }

}