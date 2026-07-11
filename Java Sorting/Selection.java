public class Selection {
    public static void Selections(int num[]) {
        for (int i=0;i<num.length-1;i++){
            int smallestIndex=i;
            for (int j = i+1; j < num.length; j++) {
                if(num[smallestIndex]<num[j]){
                    smallestIndex=j;
                }
            }
            int temp = num[smallestIndex];
            num[smallestIndex]=num[i];
            num[i]=temp;
            
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        } 

        
    }
    public static void main(String[] args) {
        int num[]={5,3,4,2,1,};
        Selections(num);
    }
    
}
