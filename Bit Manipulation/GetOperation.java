public class GetOperation{
    public static int Get(int n,int i){
        int bit_mask=1<<i;
        if ((bit_mask & n)==0){
            return 0;
        }
        else{
            return 1;
        }
    }
    public static void main(String args[]){
        System.out.println(Get(2, 0));
    }
}