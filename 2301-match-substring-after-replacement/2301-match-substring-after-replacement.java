class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean a[][]=new boolean[128][128];
        for(char b[]:mappings){
            a[b[0]][b[1]]=true;
        }
        int n=s.length(),m=sub.length();
        k:
        for(int i=0;i<=n-m;i++){
            for(int j=0;j<m;j++){
                char c1=s.charAt(i+j);
                char c2=sub.charAt(j);
                if((c1!=c2) && !a[c2][c1]){
                    continue k;
                }
            }
            return true;
        }
        return false;
    }
}