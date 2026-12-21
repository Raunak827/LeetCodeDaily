class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int i=0,j=0;
        Arrays.sort(g);
        Arrays.sort(s);
        int max=0;
        while(i<s.length && j<g.length){
            if(s[i]>=g[j]) {max++;
            j++;}
            i++;
        }
        return max;
    }
}