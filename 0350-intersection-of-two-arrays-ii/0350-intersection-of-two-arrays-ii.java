class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> set = new ArrayList<>();
        List<Integer> intersect = new ArrayList<>();
        for(int i:nums1){
            set.add(i);
        }
        for(int i:nums2){
            if(set.contains(i)){
                set.remove(Integer.valueOf(i));
                intersect.add(i);
            }
        }
        int[] result = new int[intersect.size()];
        int i = 0;
        for(Integer num:intersect){
            result[i++]=num;
        }
        return result;
    }
}