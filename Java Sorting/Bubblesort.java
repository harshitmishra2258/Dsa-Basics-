public class Bubblesort {
    public static void BubbleSort(int Arr[]) {
        int n=Arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (Arr[j]>Arr[j+1]){
                    int temp = Arr[j+1];
                    Arr[j+1]=Arr[j];
                    Arr[j]=temp;
                }
            }            
        }
        for (int i = 0; i < Arr.length; i++) {
            System.out.print(Arr[i] + " ");
        }    
    }
    public static void main(String args[]){
        int Arr[]={5,4,1,3,2};
        BubbleSort(Arr);
    }
    
}
