class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] res=new int[queries.length];
        for (int i=0;i<queries.length;i++){
            int x=queries[i][0];
            int y=queries[i][1];
            int r=queries[i][2];
            for (int[] j:points){
                int dx=j[0]-x;
                int dy=j[1]-y;
                if(dx*dx+dy*dy<=r*r) res[i]++;
            }
        }
        return res;
    }
}