public class PrefixSum {
    public static void prefixSum(int numbers[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        int prefixSum[]=new int[numbers.length];
        prefixSum[0]=numbers[0];
        for (int i = 1; i < prefixSum.length; i++) {
            prefixSum[i]=prefixSum[i-1]+numbers[i];
        }
        for (int i = 0; i < prefixSum.length; i++) {
            for (int j = i; j < prefixSum.length; j++) {
                currSum=(i==0)?prefixSum[j]:prefixSum[j]-prefixSum[i-1];
                if (currSum>maxSum){
                    maxSum=currSum;
                }
            }
            
        }
        System.out.println(maxSum);

    }
    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};
        prefixSum(numbers);
    }
    
}
