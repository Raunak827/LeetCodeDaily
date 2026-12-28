class Solution {
    public int[] findErrorNums(int[] nums) {
        
        int[] res=new int[2];
        int n=nums.length;
        int []freq=new int[n+1];
        for(int i:nums) freq[i]++;
        for(int i=1;i<freq.length;i++){
            if(freq[i]==2){
                res[0]=i;
            }
            else if(freq[i]==0)
                res[1]=i;
        }
        return res;
    }
}