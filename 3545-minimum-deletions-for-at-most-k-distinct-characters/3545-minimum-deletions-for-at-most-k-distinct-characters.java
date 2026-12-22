class Solution {
    public int minDeletion(String s, int k) {
        int d[]=new int[26];
        int ds=0;
        for(char a:s.toCharArray()){
            int x=a-'a';
            if(d[x]==0){
                ds++;
            }
            d[x]++;
        }
        if(ds==0){
            return 0;
        }
        int ans=0;
        while(ds>k){
            int mn=Integer.MAX_VALUE;
            int ps=0;
            for(int i=0;i<26;i++){
                if(d[i]!=0 && mn>d[i]){
                    mn=d[i];
                    ps=i;
                }
            }
            ans+=d[ps];
            d[ps]=0;
            ds--;
        }
        return ans;
    }
}