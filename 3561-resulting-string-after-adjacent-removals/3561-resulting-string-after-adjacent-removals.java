class Solution {
    public String resultingString(String s) {
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            int t=ans.length()-1;
            if(t>=0 && chk(ans.charAt(t),s.charAt(i))){
                ans.deleteCharAt(t);
            }else{
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
    private boolean chk(char a,char b){
        return Math.abs(a-b)==1 || Math.abs(a-b)==25;
    }
}