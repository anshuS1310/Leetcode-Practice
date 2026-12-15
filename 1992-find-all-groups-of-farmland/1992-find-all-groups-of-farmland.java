class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    int [] ar=new int[4];
                    ar[0]=i;
                    ar[1]=j;
                    fd(land,ar,i,j);
                    ans.add(ar);
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
    private void fd(int [][] g, int ar[],int i,int j){
        g[i][j]=2;
        if((i+1==g.length || g[i+1][j]==0) && (j+1==g[0].length || g[i][j+1]==0)){
            ar[2]=i;
            ar[3]=j;
            return;
        }
        if(i+1<g.length && g[i+1][j]==1){
            fd(g,ar,i+1,j);
        }
        if(j+1<g[0].length && g[i][j+1]==1){
            fd(g,ar,i,j+1);
        }
        return;
    }
}