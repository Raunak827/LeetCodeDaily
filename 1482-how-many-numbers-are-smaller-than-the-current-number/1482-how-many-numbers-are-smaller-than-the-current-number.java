class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] count=new int[101];
        for(int i:nums){
            count[i]++;
        }
        for(int i=1;i<=100;i++){
            count[i]+=count[i-1];
        }
        for(int k=0;k<nums.length;k++) {
            int pos=nums[k];
            nums[k]=pos==0 ? 0 : count[pos-1];
        }
        return nums;
    }
}