class Solution {
    public String resultingString(String s) {
        char a[]=new char[s.length()];
        int t=-1;
        for(char c:s.toCharArray()){
            if(t>=0 && (Math.abs(c-a[t])==1 || Math.abs(c-a[t])==25)){
                t--;
            }else{
                a[++t]=c;
            }
        }
        return new String(a,0,t+1);
    }
}