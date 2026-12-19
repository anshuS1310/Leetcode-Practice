class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(String a:words){
            sb.append(a);
            if(s.equals(sb.toString()) && sb.length()==s.length()){
                return true;
            }
        }
        return false;
    }
}