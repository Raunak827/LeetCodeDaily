class Solution {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        int [][] dis=new int [rows*cols][2];
        int idx=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                dis[idx][0]=i;
                dis[idx][1]=j;
                idx++;
            }
        }
        Arrays.sort(dis,(a,b)-> {
            int disA=Math.abs(a[0]-rCenter)+Math.abs(a[1]-cCenter);
            int disB=Math.abs(b[0]-rCenter)+Math.abs(b[1]-cCenter);
            return disA-disB;
        });
        return dis;
    }
}