class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ls=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            int val=Math.abs(nums[i]);
            int idx=val-1;
            if(nums[idx]>0) {nums[idx]*=-1;}
        }
        for(int i=0;i<n;i++){
            if(nums[i]>0) ls.add(i+1);
        }
        return ls;
    }
}