class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0],b=edges[0][1];
        int n=edges.length;
        int ans=0;
        for(int i=1;i<n;i++){
            if(a==edges[i][0] || a==edges[i][1]){
                ans=a;
            }else{
                ans=b;
            }
        }
        return ans;
    }
}