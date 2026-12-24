class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        int []dp=new int[n+1];
        for(int i=n-1;i>=0;i--){
            int max=0;
            for(int j=i;j<Math.min(i+k,n);j++){
                max=Math.max(max,arr[j]);
                int win=j-i+1;
                dp[i]=Math.max(dp[i],dp[j+1]+max*win);
            }
        }
        return dp[0];
    }
}