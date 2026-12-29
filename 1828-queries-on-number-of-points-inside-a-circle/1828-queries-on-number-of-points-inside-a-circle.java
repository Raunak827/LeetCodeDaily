class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] res=new int[queries.length];
        for (int i=0;i<queries.length;i++){
            int pts=0;
            for (int j=0;j<points.length;j++){
                int dist=((queries[i][0]-points[j][0])*(queries[i][0]-points[j][0]))+((queries[i][1]-points[j][1])*(queries[i][1]-points[j][1]));
                if(dist<=queries[i][2]*queries[i][2]) pts++;
            }
            res[i]=pts;
        }
        return res;
    }
}