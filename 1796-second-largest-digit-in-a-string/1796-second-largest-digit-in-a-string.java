class Solution {
    public int secondHighest(String s) {
        int max=-1,smax=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='0' && c<='9'){
                int num=c-'0';
                if(num>max){
                    smax=max;
                    max=num;
                }
                else if(num>smax && num!=max){
                    smax=num;
                }
            }
        }
        return smax;
    }
}