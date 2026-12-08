class Solution {
    public int numIslands(char[][] grid) {
        int c=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    c++;
                    dfs(grid,i,j);
                }
            }
        }
        return c;
    }
    private void dfs(char [][] g, int i, int j){
        g[i][j]='*';
        if(i<g.length-1 && g[i+1][j]=='1'){
            dfs(g,i+1,j);
        }
        if(j<g[0].length-1 && g[i][j+1]=='1'){
            dfs(g,i,j+1);
        }
        if(i>0 && g[i-1][j]=='1'){
            dfs(g,i-1,j);
        }
        if(j>0 && g[i][j-1]=='1'){
            dfs(g,i,j-1);
        }
    }
}