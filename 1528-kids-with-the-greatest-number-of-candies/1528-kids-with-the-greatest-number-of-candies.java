class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max=Integer.MIN_VALUE;
        for (int i:candies){
            max=Math.max(i,max);
        }
        int need=max-extraCandies;
        List<Boolean> res=new ArrayList<>();
        for(int i=0;i<candies.length;i++){
            res.add(need<=candies[i]);
        }
        return res;
    }
}