class Solution {
    public int secondHighest(String s) {
        int h=-1,sc=-1;
        for(char c:s.toCharArray()){
            if(c>='a' && c<='z'){
                continue;
            }
            int d=c-'0';
            if(d>h){
                sc=h;
                h=d;
            }else if(d==h){   
            }else if(d>sc){
                sc=d;
            }
        }
        return sc;
    }
}