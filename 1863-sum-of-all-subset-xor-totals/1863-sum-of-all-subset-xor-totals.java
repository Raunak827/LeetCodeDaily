class Solution {
    public int subsetXORSum(int[] nums) {
        return dfs(nums,0,0);
    }
    private int dfs(int[] nums,int idx,int curr){
        if(idx==nums.length) return curr;
        int include=dfs(nums,idx+1,curr^nums[idx]);
        int exclude=dfs(nums,idx+1,curr);
        return include+exclude;
    }
}