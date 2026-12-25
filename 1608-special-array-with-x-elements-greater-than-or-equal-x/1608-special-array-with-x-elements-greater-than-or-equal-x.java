class Solution {
    public int specialArray(int[] nums) {
        int []freq=new int [1001];
        for(int i:nums){
            freq[i]++;
        }
        int n=nums.length;
        for(int i=0;i<1001;i++){
            if(i==n) return i;
            n-=freq[i];
        }
        return -1;

    }
}