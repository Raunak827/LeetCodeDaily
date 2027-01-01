class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        return ksum(nums,target,4,0);
    }
    private List<List<Integer>> ksum(int[] nums, long target, int k, int index){
        int n=nums.length;
        List<List<Integer>> res=new ArrayList<>();
        if(index>=n) return res;
        if (k==2){
            int i=index,j=n-1;
            while(i<j){
                long sum=(long)nums[i]+nums[j];
                if(sum==target){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    res.add(temp);
                    while(i<j && nums[i]==nums[i+1]) i++;
                    while(i<j && nums[j]==nums[j-1]) j--;
                    i++;
                    j--;
                }
                else if(sum<target) i++;
                else j--;
            }
        }
        else{
            for(int i=index;i<n-k+1;i++){
                List<List<Integer>> temp=ksum(nums,target-nums[i], k-1,i+1);
                for(List<Integer> t : temp) t.add(0,nums[i]);
                res.addAll(temp);
                while(i<n-1 && nums[i]==nums[i+1]) i++;
            }
        }
        return res;
    }
}