class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb=new StringBuilder();
        int lvl=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c==')') lvl-=1;
            if(lvl>0) sb.append(c);
            if(c=='(') lvl++;
        }
        return sb.toString();
    }
}