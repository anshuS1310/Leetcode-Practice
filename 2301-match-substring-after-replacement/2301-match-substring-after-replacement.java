class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean a[][]=new boolean[128][128];
        for(char b[]:mappings){
            a[b[0]][b[1]]=true;
        }
        int n=s.length(),m=sub.length();
        char []s1=s.toCharArray();
        char []sub1=sub.toCharArray();
        k:
        for(int i=0;i<=n-m;i++){
            for(int j=0;j<m;j++){
                char c1=s1[i+j];
                char c2=sub1[j];
                if((c1!=c2) && !a[c2][c1]){
                    continue k;
                }
            }
            return true;
        }
        return false;
    }
}