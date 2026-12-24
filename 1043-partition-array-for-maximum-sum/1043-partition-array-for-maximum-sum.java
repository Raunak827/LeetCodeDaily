class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        int []dp=new int[n+1];
        dp[0]=0;
        for(int i=1;i<n+1;i++){
            int max=Integer.MIN_VALUE;
            for(int j=i-1;j>=0 && i-j<=k;j--){
                max=Math.max(max,arr[j]);
                
                dp[i]=Math.max(dp[i],dp[j]+(max*(i-j)));
            }
        }
        return dp[n];
    }
}