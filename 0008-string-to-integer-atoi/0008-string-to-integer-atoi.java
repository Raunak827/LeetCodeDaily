class Solution {
    public int myAtoi(String s) {
        long sum=0;
        int n = s.length();
        int i=0;
        while(i<n && s.charAt(i)==' ') i++;
        if(i==n) return 0;
        int max=Integer.MAX_VALUE;
        int min=Integer.MIN_VALUE;
        int sign=1;
        if(s.charAt(i)=='-'){
            sign=-1;
            i++;
        }
        else if(s.charAt(i)=='+') i++;
        
        for(;i<n;i++){
            char c=s.charAt(i);
            if(c>='0' && c<='9'){
                sum=(sum*10)+(c-'0');
            }
            else break;
            if(sign*sum<=min) return min;
            if(sign*sum>=max) return max;
        }
        return (int)(sum*sign);
    }
}