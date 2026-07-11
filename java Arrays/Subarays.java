public class Subarays {
    public static void Subarray(int Subarray[]) {
        for (int i = 0; i <Subarray.length; i++) {
            for (int j = i; j <Subarray.length; j++) {
                for (int k = i; k <=j; k++) {
                    System.out.print(Subarray[k]+" ");
                }
                   
                System.out.println(); 
                
            }
            System.out.println();
                
        
        }
         
    }
    public static void main(String[] args) {
        int Subarray[]={2,3,4,5,6};
        Subarray(Subarray);
        
    }
    
}
