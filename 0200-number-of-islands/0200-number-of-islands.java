class Solution {
    public int numIslands(char[][] grid) {
        int c=0;
        int lr=grid.length;
        int lc=grid[0].length;
        for(int i=0;i<lr;i++){
            for(int j=0;j<lc;j++){
                if(grid[i][j]=='1'){
                    c++;
                    dfs(grid,i,j,lr-1,lc-1);
                }
            }
        }
        return c;
    }
    private void dfs(char [][] g, int i, int j,int lr,int lc){
        g[i][j]='0';
        if(i<lr && g[i+1][j]=='1'){
            dfs(g,i+1,j,lr,lc);
        }
        if(j<lc && g[i][j+1]=='1'){
            dfs(g,i,j+1,lr,lc);
        }
        if(i>0 && g[i-1][j]=='1'){
            dfs(g,i-1,j,lr,lc);
        }
        if(j>0 && g[i][j-1]=='1'){
            dfs(g,i,j-1,lr,lc);
        }
    }
}