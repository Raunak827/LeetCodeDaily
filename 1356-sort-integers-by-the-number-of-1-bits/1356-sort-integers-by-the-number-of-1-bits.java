class Solution {
    public int[] sortByBits(int[] arr) {
        Integer[] a=new Integer[arr.length];
        for(int i=0;i<arr.length;i++) a[i]=arr[i];
        Arrays.sort(a,(x,y) -> {
            if(Integer.bitCount(x)!=Integer.bitCount(y)) return Integer.bitCount(x)-Integer.bitCount(y);
            return x-y;
        });
        for(int i=0;i<arr.length;i++) arr[i]=a[i];
        return arr;
    }
}