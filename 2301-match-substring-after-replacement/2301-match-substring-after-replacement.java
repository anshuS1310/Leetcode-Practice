class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> mp=new HashMap<>();
        for(char a[]:mappings){  
            if(s.indexOf(a[1])!=-1){
                mp.computeIfAbsent(a[0],k->new HashSet<>()).add(a[1]);
            } 
        }
        int n=s.length(),m=sub.length();
        for(int i=0;i<=n-m;i++){
            boolean ans=true;
            for(int j=0;j<m;j++){
                char a=s.charAt(i+j);
                char b=sub.charAt(j);
                if(a!=b && (!mp.containsKey(b) || !mp.get(b).contains(a))){
                    ans=false;
                    break;
                }
            }
            if(ans){
                return true;
            }
        }
        return false;

    }
}