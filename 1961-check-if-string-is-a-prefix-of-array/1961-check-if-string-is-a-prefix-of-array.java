class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int a=0,n=s.length();
        for(String w:words){
            if(!s.startsWith(w,a)){
                return false;
            }
            a+=w.length();
            if(a==n){
                return true;
            }
        }
        return false;
    }
}